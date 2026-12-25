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
public final class swa extends FrameLayout implements r28 {
    public static final int M = 0;
    public int H;
    public boolean I;
    public String J;
    public kia K;
    public rwa L;
    public final b34[] a;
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

    public swa(Activity activity, z6c z6cVar) {
        super(activity);
        this.a = new b34[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            b34[] b34VarArr = this.a;
            if (i < b34VarArr.length) {
                b34VarArr[i] = new b34(this, activity, z6cVar);
                addView(this.a[i], eff.c(-1.0f, -1));
                i++;
            } else {
                b34VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            }
        }
    }

    public static void a(b34 b34Var, TLRPC.WebPage webPage, String str) {
        yg0 yg0Var = (yg0) b34Var.r;
        ((ImageView) b34Var.c).setImageResource(2131232219);
        ((ImageView) b34Var.c).setVisibility(0);
        ((FrameLayout) b34Var.h).setVisibility(8);
        ((ImageView) b34Var.s).setVisibility(0);
        String str2 = webPage.site_name;
        if (str2 == null) {
            str2 = webPage.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((q4b) b34Var.d).l(str2, false);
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
        ((q4b) b34Var.e).l(str3, false);
        TLRPC.Photo photo = webPage.photo;
        if (photo != null) {
            TLRPC.PhotoSize y = mk4.y(photo.sizes, 320, false, null, false);
            TLRPC.PhotoSize y2 = mk4.y(webPage.photo.sizes, cn.M(40.0f), false, null, false);
            if (y != null) {
                yg0Var.setRoundRadius(cn.M(4.0f));
                yg0Var.h(1, 0L, tz5.f(y, webPage.photo), tz5.f(y2, webPage.photo), webPage, "50_50", "50_50_b", null);
                yg0Var.setVisibility(0);
            } else {
                yg0Var.setVisibility(8);
            }
        } else {
            yg0Var.setVisibility(8);
        }
        ((LinearLayout) b34Var.b).setClickable(false);
    }

    public static void b(yg0 yg0Var, l17 l17Var) {
        if (l17Var == null) {
            yg0Var.setVisibility(8);
            return;
        }
        int i = l17Var.C;
        yg0Var.setVisibility(0);
        yg0Var.r();
        String str = l17Var.c;
        if (str != null) {
            yg0Var.p(str, null, null);
        } else if (l17Var.I != null) {
            if (l17Var.b) {
                StringBuilder l = bxb.l(i, "vthumb://", ":");
                l.append(l17Var.I);
                yg0Var.p(l.toString(), null, null);
                return;
            }
            yg0Var.s(l17Var.J, l17Var.K, true);
            yg0Var.p("thumb://" + i + ":" + l17Var.I, null, null);
        } else {
            yg0Var.setImageDrawable(null);
        }
    }

    public final String c(b34 b34Var) {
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
                sb.append(uo6.M0(2131745463, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                if (size2 == 1) {
                    r = im3.k(i2, longValue);
                } else {
                    r = im3.r(i2, longValue);
                }
                sb.append(r);
            }
        }
        String a0 = uo6.a0(null, null, 2131744995, sb.toString());
        q4b q4bVar = (q4b) b34Var.e;
        if (q4bVar.getMeasuredWidth() <= 0) {
            measuredWidth = cn.q.x - cn.M(140.0f);
        } else {
            measuredWidth = q4bVar.getMeasuredWidth();
        }
        float f = measuredWidth;
        if (arrayList.size() <= 2 && q4bVar.getPaint().measureText(a0) <= f) {
            return a0;
        }
        return uo6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
        if (i == v28.y0 && this.x != null && i2 == this.c) {
            jv6 jv6Var = (jv6) objArr[0];
            for (int i3 = 0; i3 < jv6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) jv6Var.n(i3);
                if (webPage != null && webPage.id == this.x.id) {
                    if (webPage instanceof TLRPC.TL_webPageEmpty) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            rwa rwaVar = this.L;
                            if (rwaVar != null) {
                                ((kn3) rwaVar).g(0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.swa.e(java.lang.CharSequence, boolean):void");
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
        this.d = yuc.h(k5.a(i).a).e();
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
        int i3 = v28.y0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                v28.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            v28.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            v28.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        boolean z;
        rwa rwaVar;
        l17 l17Var;
        l17 l17Var2;
        int i2;
        h(i);
        this.d = yuc.h(k5.a(i).a).e();
        this.e = arrayList;
        this.h = false;
        l17 l17Var3 = null;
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
        b34[] b34VarArr = this.a;
        b34 b34Var = b34VarArr[0];
        q4b q4bVar = (q4b) b34Var.e;
        yg0[] yg0VarArr = (yg0[]) b34Var.n;
        q4b q4bVar2 = (q4b) b34Var.d;
        ((ImageView) b34Var.c).setImageResource(2131231118);
        ((ImageView) b34Var.c).setVisibility(0);
        ((yg0) b34Var.r).setVisibility(8);
        ((FrameLayout) b34Var.h).setVisibility(0);
        ((ImageView) b34Var.s).setVisibility(8);
        ((LinearLayout) b34Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList2.get(i5);
                i5++;
                if (((l17) obj).b) {
                    i3++;
                } else {
                    i4++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                if (((l17) arrayList2.get(0)).b) {
                    i2 = 2131744989;
                } else {
                    i2 = 2131745000;
                }
                q4bVar2.l(uo6.M0(i2, null), false);
            } else if (i3 == 0) {
                q4bVar2.l(uo6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i4 == 0) {
                q4bVar2.l(uo6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                q4bVar2.l(uo6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            q4bVar.l(c(b34Var), false);
            yg0 yg0Var = yg0VarArr[0];
            if (arrayList2.size() > 0) {
                l17Var = (l17) arrayList2.get(0);
            } else {
                l17Var = null;
            }
            b(yg0Var, l17Var);
            yg0 yg0Var2 = yg0VarArr[1];
            if (arrayList2.size() > 1) {
                l17Var2 = (l17) arrayList2.get(1);
            } else {
                l17Var2 = null;
            }
            b(yg0Var2, l17Var2);
            yg0 yg0Var3 = yg0VarArr[2];
            if (arrayList2.size() > 2) {
                l17Var3 = (l17) arrayList2.get(2);
            }
            b(yg0Var3, l17Var3);
        } else {
            q4bVar2.l("", false);
            q4bVar.l("", false);
            for (yg0 yg0Var4 : yg0VarArr) {
                yg0Var4.setVisibility(8);
            }
        }
        b34 b34Var2 = b34VarArr[0];
        String str = this.J;
        if (str != null) {
            ((q4b) b34Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b != b2 && (rwaVar = this.L) != null) {
            ((kn3) rwaVar).g(b2);
        }
    }

    public final void j() {
        b34[] b34VarArr;
        kia kiaVar = this.K;
        if (kiaVar != null) {
            cn.r(kiaVar);
            this.K = null;
        }
        this.I = false;
        for (b34 b34Var : this.a) {
            q4b q4bVar = (q4b) b34Var.e;
            q4bVar.setAlpha(1.0f);
            q4bVar.setScaleX(1.0f);
            q4bVar.setScaleY(1.0f);
            ((q4b) b34Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        b34[] b34VarArr = this.a;
        b34 b34Var = b34VarArr[0];
        b34 b34Var2 = b34VarArr[1];
        b34VarArr[0] = b34Var2;
        b34VarArr[1] = b34Var;
        b34Var2.getClass();
        b34VarArr[0].setVisibility(0);
        b34VarArr[0].setScaleX(0.8f);
        b34VarArr[0].setScaleY(0.8f);
        b34VarArr[0].setAlpha(0.0f);
        b34VarArr[0].setTranslationY(cn.M(20.0f));
        ViewPropertyAnimator translationY = b34VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        k93 k93Var = k93.h;
        k09.u(translationY, k93Var, 320L);
        b34 b34Var3 = b34VarArr[1];
        b34Var3.getClass();
        b34Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-cn.M(20.0f)).setInterpolator(k93Var).setDuration(320L).withEndAction(new kia(b34Var3, (byte) 16)).start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        v28.f(this.c).b(this, v28.y0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        v28.f(this.c).n(this, v28.y0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (b34 b34Var : this.a) {
            ((LinearLayout) b34Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(rwa rwaVar) {
        this.L = rwaVar;
    }
}
