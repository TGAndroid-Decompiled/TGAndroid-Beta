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
public final class hka extends FrameLayout implements as7 {
    public static final int J = 0;
    public int E;
    public boolean F;
    public String G;
    public d1a H;
    public gka I;
    public final dy3[] a;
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

    public hka(Activity activity, stb stbVar) {
        super(activity);
        this.a = new dy3[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            dy3[] dy3VarArr = this.a;
            if (i < dy3VarArr.length) {
                dy3VarArr[i] = new dy3(this, activity, stbVar);
                addView(this.a[i], sye.c(-1.0f, -1));
                i++;
            } else {
                dy3VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            }
        }
    }

    public static void a(dy3 dy3Var, TLRPC.WebPage webPage, String str) {
        bf0 bf0Var = (bf0) dy3Var.r;
        ((ImageView) dy3Var.c).setImageResource(2131232212);
        ((ImageView) dy3Var.c).setVisibility(0);
        ((FrameLayout) dy3Var.h).setVisibility(8);
        ((ImageView) dy3Var.s).setVisibility(0);
        String str2 = webPage.site_name;
        if (str2 == null) {
            str2 = webPage.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((ura) dy3Var.d).l(str2, false);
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
        ((ura) dy3Var.e).l(str3, false);
        TLRPC.Photo photo = webPage.photo;
        if (photo != null) {
            TLRPC.PhotoSize x = qe4.x(photo.sizes, 320, false, null, false);
            TLRPC.PhotoSize x2 = qe4.x(webPage.photo.sizes, pl.M(40.0f), false, null, false);
            if (x != null) {
                bf0Var.setRoundRadius(pl.M(4.0f));
                bf0Var.i(1, 0L, er5.f(x, webPage.photo), er5.f(x2, webPage.photo), webPage, "50_50", "50_50_b", null);
                bf0Var.setVisibility(0);
            } else {
                bf0Var.setVisibility(8);
            }
        } else {
            bf0Var.setVisibility(8);
        }
        ((LinearLayout) dy3Var.b).setClickable(false);
    }

    public static void b(bf0 bf0Var, ms6 ms6Var) {
        if (ms6Var == null) {
            bf0Var.setVisibility(8);
            return;
        }
        int i = ms6Var.C;
        bf0Var.setVisibility(0);
        bf0Var.r();
        String str = ms6Var.c;
        if (str != null) {
            bf0Var.p(str, null, null);
        } else if (ms6Var.I != null) {
            if (ms6Var.b) {
                StringBuilder l = ep9.l(i, "vthumb://", ":");
                l.append(ms6Var.I);
                bf0Var.p(l.toString(), null, null);
                return;
            }
            bf0Var.s(ms6Var.J, ms6Var.K, true);
            bf0Var.p("thumb://" + i + ":" + ms6Var.I, null, null);
        } else {
            bf0Var.setImageDrawable(null);
        }
    }

    public final String c(dy3 dy3Var) {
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
                sb.append(qf6.M0(2131745613, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                if (size2 == 1) {
                    r = vh3.k(i2, longValue);
                } else {
                    r = vh3.r(i2, longValue);
                }
                sb.append(r);
            }
        }
        String a0 = qf6.a0(null, null, 2131745151, sb.toString());
        ura uraVar = (ura) dy3Var.e;
        if (uraVar.getMeasuredWidth() <= 0) {
            measuredWidth = pl.q.x - pl.M(140.0f);
        } else {
            measuredWidth = uraVar.getMeasuredWidth();
        }
        float f = measuredWidth;
        if (arrayList.size() <= 2 && uraVar.getPaint().measureText(a0) <= f) {
            return a0;
        }
        return qf6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
    }

    public final void d() {
        if (this.y != 0) {
            ConnectionsManager.getInstance(k5.a(this.c).a).cancelRequest(this.y, true);
            this.y = 0;
        }
        this.E++;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i == es7.w0 && this.x != null && i2 == this.c) {
            bm6 bm6Var = (bm6) objArr[0];
            for (int i3 = 0; i3 < bm6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) bm6Var.n(i3);
                if (webPage != null && webPage.id == this.x.id) {
                    if (webPage instanceof TLRPC.TL_webPageEmpty) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            gka gkaVar = this.I;
                            if (gkaVar != null) {
                                ((xi3) gkaVar).f(0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.hka.e(java.lang.CharSequence, boolean):void");
    }

    public final bf0 f(int i) {
        bf0[] bf0VarArr;
        if (this.b == 1 && (bf0VarArr = (bf0[]) this.a[0].n) != null && i >= 0 && i < bf0VarArr.length && bf0VarArr[i].getVisibility() == 0) {
            return bf0VarArr[i];
        }
        return null;
    }

    public final void g(int i) {
        h(i);
        this.d = ygc.h(k5.a(i).a).e();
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
        int i3 = es7.w0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                es7.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            es7.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            es7.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        boolean z;
        gka gkaVar;
        ms6 ms6Var;
        ms6 ms6Var2;
        int i2;
        h(i);
        this.d = ygc.h(k5.a(i).a).e();
        this.e = arrayList;
        this.h = false;
        ms6 ms6Var3 = null;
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
        dy3[] dy3VarArr = this.a;
        dy3 dy3Var = dy3VarArr[0];
        ura uraVar = (ura) dy3Var.e;
        bf0[] bf0VarArr = (bf0[]) dy3Var.n;
        ura uraVar2 = (ura) dy3Var.d;
        ((ImageView) dy3Var.c).setImageResource(2131231117);
        ((ImageView) dy3Var.c).setVisibility(0);
        ((bf0) dy3Var.r).setVisibility(8);
        ((FrameLayout) dy3Var.h).setVisibility(0);
        ((ImageView) dy3Var.s).setVisibility(8);
        ((LinearLayout) dy3Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList2.get(i5);
                i5++;
                if (((ms6) obj).b) {
                    i3++;
                } else {
                    i4++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                if (((ms6) arrayList2.get(0)).b) {
                    i2 = 2131745145;
                } else {
                    i2 = 2131745156;
                }
                uraVar2.l(qf6.M0(i2, null), false);
            } else if (i3 == 0) {
                uraVar2.l(qf6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i4 == 0) {
                uraVar2.l(qf6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                uraVar2.l(qf6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            uraVar.l(c(dy3Var), false);
            bf0 bf0Var = bf0VarArr[0];
            if (arrayList2.size() > 0) {
                ms6Var = (ms6) arrayList2.get(0);
            } else {
                ms6Var = null;
            }
            b(bf0Var, ms6Var);
            bf0 bf0Var2 = bf0VarArr[1];
            if (arrayList2.size() > 1) {
                ms6Var2 = (ms6) arrayList2.get(1);
            } else {
                ms6Var2 = null;
            }
            b(bf0Var2, ms6Var2);
            bf0 bf0Var3 = bf0VarArr[2];
            if (arrayList2.size() > 2) {
                ms6Var3 = (ms6) arrayList2.get(2);
            }
            b(bf0Var3, ms6Var3);
        } else {
            uraVar2.l("", false);
            uraVar.l("", false);
            for (bf0 bf0Var4 : bf0VarArr) {
                bf0Var4.setVisibility(8);
            }
        }
        dy3 dy3Var2 = dy3VarArr[0];
        String str = this.G;
        if (str != null) {
            ((ura) dy3Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b != b2 && (gkaVar = this.I) != null) {
            ((xi3) gkaVar).f(b2);
        }
    }

    public final void j() {
        dy3[] dy3VarArr;
        d1a d1aVar = this.H;
        if (d1aVar != null) {
            pl.r(d1aVar);
            this.H = null;
        }
        this.F = false;
        for (dy3 dy3Var : this.a) {
            ura uraVar = (ura) dy3Var.e;
            uraVar.setAlpha(1.0f);
            uraVar.setScaleX(1.0f);
            uraVar.setScaleY(1.0f);
            ((ura) dy3Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        dy3[] dy3VarArr = this.a;
        dy3 dy3Var = dy3VarArr[0];
        dy3 dy3Var2 = dy3VarArr[1];
        dy3VarArr[0] = dy3Var2;
        dy3VarArr[1] = dy3Var;
        dy3Var2.getClass();
        dy3VarArr[0].setVisibility(0);
        dy3VarArr[0].setScaleX(0.8f);
        dy3VarArr[0].setScaleY(0.8f);
        dy3VarArr[0].setAlpha(0.0f);
        dy3VarArr[0].setTranslationY(pl.M(20.0f));
        ViewPropertyAnimator translationY = dy3VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        k63 k63Var = k63.h;
        op8.t(translationY, k63Var, 320L);
        dy3 dy3Var3 = dy3VarArr[1];
        dy3Var3.getClass();
        dy3Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-pl.M(20.0f)).setInterpolator(k63Var).setDuration(320L).withEndAction(new d1a(dy3Var3, (byte) 24)).start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        es7.f(this.c).b(this, es7.w0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        es7.f(this.c).n(this, es7.w0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (dy3 dy3Var : this.a) {
            ((LinearLayout) dy3Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(gka gkaVar) {
        this.I = gkaVar;
    }
}
