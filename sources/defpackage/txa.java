package defpackage;

import android.app.Activity;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashMap;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
public final class txa extends FrameLayout implements f38 {
    public static final int M = 0;
    public int H;
    public boolean I;
    public String J;
    public fka K;
    public sxa L;
    public final d34[] a;
    public byte b;
    public int c;
    public long d;
    public ArrayList e;
    public final ArrayList f;
    public boolean h;
    public boolean n;
    public String r;
    public final ArrayList s;
    public final HashMap w;
    public TLRPC.WebPage x;
    public int y;

    public txa(Activity activity, h8c h8cVar) {
        super(activity);
        this.a = new d34[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            d34[] d34VarArr = this.a;
            if (i < d34VarArr.length) {
                d34VarArr[i] = new d34(this, activity, h8cVar);
                addView(this.a[i], mgf.c(-1.0f, -1));
                i++;
            } else {
                d34VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            }
        }
    }

    public static void a(d34 d34Var, TLRPC.WebPage webPage, String str) {
        yg0 yg0Var = (yg0) d34Var.r;
        ((ImageView) d34Var.c).setImageResource(2131232219);
        ((ImageView) d34Var.c).setVisibility(0);
        ((FrameLayout) d34Var.h).setVisibility(8);
        ((ImageView) d34Var.s).setVisibility(0);
        String str2 = webPage.site_name;
        if (str2 == null) {
            str2 = webPage.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((p5b) d34Var.d).l(str2, false);
        String str3 = webPage.title;
        if (str3 == null || webPage.site_name == null) {
            str3 = webPage.description;
        }
        if (str3 == null) {
            String str4 = webPage.display_url;
            if (str4 != null) {
                str = str4;
            }
            str3 = str;
        }
        ((p5b) d34Var.e).l(str3, false);
        TLRPC.Photo photo = webPage.photo;
        if (photo != null) {
            TLRPC.PhotoSize y = ok4.y(photo.sizes, 320, false, null, false);
            TLRPC.PhotoSize y2 = ok4.y(webPage.photo.sizes, cn.M(40.0f), false, null, false);
            if (y != null) {
                yg0Var.setRoundRadius(cn.M(4.0f));
                yg0Var.h(1, 0L, xz5.f(y, webPage.photo), xz5.f(y2, webPage.photo), webPage, "50_50", "50_50_b", null);
                yg0Var.setVisibility(0);
            } else {
                yg0Var.setVisibility(8);
            }
        } else {
            yg0Var.setVisibility(8);
        }
        ((LinearLayout) d34Var.b).setClickable(false);
    }

    public static void b(yg0 yg0Var, a27 a27Var) {
        if (a27Var == null) {
            yg0Var.setVisibility(8);
            return;
        }
        int i = a27Var.C;
        yg0Var.setVisibility(0);
        yg0Var.r();
        String str = a27Var.c;
        if (str != null) {
            yg0Var.p(str, null, null);
        } else if (a27Var.I != null) {
            if (a27Var.b) {
                StringBuilder k = xyb.k(i, "vthumb://", ":");
                k.append(a27Var.I);
                yg0Var.p(k.toString(), null, null);
                return;
            }
            yg0Var.s(a27Var.J, a27Var.K, true);
            yg0Var.p("thumb://" + i + ":" + a27Var.I, null, null);
        } else {
            yg0Var.setImageDrawable(null);
        }
    }

    public final String c(d34 d34Var) {
        int measuredWidth;
        String r;
        ArrayList arrayList = this.f;
        if (arrayList.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            long longValue = ((Long) obj).longValue();
            if (sb.length() > 0) {
                sb.append(", ");
            }
            if (longValue == this.d) {
                sb.append(xo6.M0(2131745460, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                if (size2 == 1) {
                    r = km3.k(i2, longValue);
                } else {
                    r = km3.r(i2, longValue);
                }
                sb.append(r);
            }
        }
        String a0 = xo6.a0(null, null, 2131744992, sb.toString());
        p5b p5bVar = (p5b) d34Var.e;
        if (p5bVar.getMeasuredWidth() <= 0) {
            measuredWidth = cn.q.x - cn.M(140.0f);
        } else {
            measuredWidth = p5bVar.getMeasuredWidth();
        }
        float f = measuredWidth;
        if (arrayList.size() <= 2 && p5bVar.getPaint().measureText(a0) <= f) {
            return a0;
        }
        return xo6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
    }

    public final void d() {
        if (this.y != 0) {
            ConnectionsManager.getInstance(k5.a(this.c).a).cancelRequest(this.y, true);
            this.y = 0;
        }
        this.H++;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i == j38.y0 && this.x != null && i2 == this.c) {
            mv6 mv6Var = (mv6) objArr[0];
            for (int i3 = 0; i3 < mv6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) mv6Var.n(i3);
                if (webPage != null && webPage.id == this.x.id) {
                    if (webPage instanceof TLRPC.TL_webPageEmpty) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            sxa sxaVar = this.L;
                            if (sxaVar != null) {
                                ((mn3) sxaVar).g(0);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (webPage instanceof TLRPC.TL_webPage) {
                        this.x = webPage;
                        ArrayList arrayList = this.s;
                        if (arrayList.isEmpty()) {
                            str = "";
                        } else {
                            str = TextUtils.join(" ", arrayList).toString();
                        }
                        HashMap hashMap = this.w;
                        if (!hashMap.containsKey(str)) {
                            hashMap.put(str, webPage);
                        }
                        a(this.a[0], webPage, str);
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final void e(java.lang.CharSequence r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.txa.e(java.lang.CharSequence, boolean):void");
    }

    public final yg0 f(int i) {
        yg0[] yg0VarArr;
        if (this.b == 1 && (yg0VarArr = (yg0[]) this.a[0].n) != null && i >= 0 && i < yg0VarArr.length && yg0VarArr[i].getVisibility() == 0) {
            return yg0VarArr[i];
        }
        return null;
    }

    public final void g(int i) {
        h(i);
        this.d = hwc.h(k5.a(i).a).e();
        this.e = null;
        this.h = true;
        this.n = true;
        this.r = null;
        this.x = null;
        d();
        this.s.clear();
    }

    public TLRPC.WebPage getLoadedWebPage() {
        return this.x;
    }

    public int getMode() {
        return this.b;
    }

    public final void h(int i) {
        int i2 = this.c;
        int i3 = j38.y0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                j38.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            j38.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            j38.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        boolean z;
        sxa sxaVar;
        a27 a27Var;
        a27 a27Var2;
        int i2;
        h(i);
        this.d = hwc.h(k5.a(i).a).e();
        this.e = arrayList;
        this.h = false;
        a27 a27Var3 = null;
        this.x = null;
        d();
        this.s.clear();
        byte b = this.b;
        if (b != 1 && b != 0) {
            z = true;
        } else {
            z = false;
        }
        this.b = (byte) 1;
        if (z) {
            k();
        }
        d34[] d34VarArr = this.a;
        d34 d34Var = d34VarArr[0];
        p5b p5bVar = (p5b) d34Var.e;
        yg0[] yg0VarArr = (yg0[]) d34Var.n;
        p5b p5bVar2 = (p5b) d34Var.d;
        ((ImageView) d34Var.c).setImageResource(2131231118);
        ((ImageView) d34Var.c).setVisibility(0);
        ((yg0) d34Var.r).setVisibility(8);
        ((FrameLayout) d34Var.h).setVisibility(0);
        ((ImageView) d34Var.s).setVisibility(8);
        ((LinearLayout) d34Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList2.get(i5);
                i5++;
                if (((a27) obj).b) {
                    i3++;
                } else {
                    i4++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                if (((a27) arrayList2.get(0)).b) {
                    i2 = 2131744986;
                } else {
                    i2 = 2131744997;
                }
                p5bVar2.l(xo6.M0(i2, null), false);
            } else if (i3 == 0) {
                p5bVar2.l(xo6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i4 == 0) {
                p5bVar2.l(xo6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                p5bVar2.l(xo6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            p5bVar.l(c(d34Var), false);
            yg0 yg0Var = yg0VarArr[0];
            if (arrayList2.size() > 0) {
                a27Var = (a27) arrayList2.get(0);
            } else {
                a27Var = null;
            }
            b(yg0Var, a27Var);
            yg0 yg0Var2 = yg0VarArr[1];
            if (arrayList2.size() > 1) {
                a27Var2 = (a27) arrayList2.get(1);
            } else {
                a27Var2 = null;
            }
            b(yg0Var2, a27Var2);
            yg0 yg0Var3 = yg0VarArr[2];
            if (arrayList2.size() > 2) {
                a27Var3 = (a27) arrayList2.get(2);
            }
            b(yg0Var3, a27Var3);
        } else {
            p5bVar2.l("", false);
            p5bVar.l("", false);
            for (yg0 yg0Var4 : yg0VarArr) {
                yg0Var4.setVisibility(8);
            }
        }
        d34 d34Var2 = d34VarArr[0];
        String str = this.J;
        if (str != null) {
            ((p5b) d34Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b != b2 && (sxaVar = this.L) != null) {
            ((mn3) sxaVar).g(b2);
        }
    }

    public final void j() {
        d34[] d34VarArr;
        fka fkaVar = this.K;
        if (fkaVar != null) {
            cn.r(fkaVar);
            this.K = null;
        }
        this.I = false;
        for (d34 d34Var : this.a) {
            p5b p5bVar = (p5b) d34Var.e;
            p5bVar.setAlpha(1.0f);
            p5bVar.setScaleX(1.0f);
            p5bVar.setScaleY(1.0f);
            ((p5b) d34Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        d34[] d34VarArr = this.a;
        d34 d34Var = d34VarArr[0];
        d34 d34Var2 = d34VarArr[1];
        d34VarArr[0] = d34Var2;
        d34VarArr[1] = d34Var;
        d34Var2.getClass();
        d34VarArr[0].setVisibility(0);
        d34VarArr[0].setScaleX(0.8f);
        d34VarArr[0].setScaleY(0.8f);
        d34VarArr[0].setAlpha(0.0f);
        d34VarArr[0].setTranslationY(cn.M(20.0f));
        ViewPropertyAnimator translationY = d34VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        m93 m93Var = m93.h;
        j19.u(translationY, m93Var, 320L);
        d34 d34Var3 = d34VarArr[1];
        d34Var3.getClass();
        d34Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-cn.M(20.0f)).setInterpolator(m93Var).setDuration(320L).withEndAction(new fka(d34Var3, (byte) 14)).start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        j38.f(this.c).b(this, j38.y0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        j38.f(this.c).n(this, j38.y0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (d34 d34Var : this.a) {
            ((LinearLayout) d34Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(sxa sxaVar) {
        this.L = sxaVar;
    }
}
