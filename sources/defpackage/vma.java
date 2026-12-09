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
public final class vma extends FrameLayout implements zu7 {
    public static final int J = 0;
    public int E;
    public boolean F;
    public String G;
    public jea H;
    public uma I;
    public final my3[] a;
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

    public vma(Activity activity, iwb iwbVar) {
        super(activity);
        this.a = new my3[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            my3[] my3VarArr = this.a;
            if (i < my3VarArr.length) {
                my3VarArr[i] = new my3(this, activity, iwbVar);
                addView(this.a[i], k1f.c(-1.0f, -1));
                i++;
            } else {
                my3VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            }
        }
    }

    public static void a(my3 my3Var, TLRPC.WebPage webPage, String str) {
        lf0 lf0Var = (lf0) my3Var.r;
        ((ImageView) my3Var.c).setImageResource(2131232214);
        ((ImageView) my3Var.c).setVisibility(0);
        ((FrameLayout) my3Var.h).setVisibility(8);
        ((ImageView) my3Var.s).setVisibility(0);
        String str2 = webPage.site_name;
        if (str2 == null) {
            str2 = webPage.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((qua) my3Var.d).l(str2, false);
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
        ((qua) my3Var.e).l(str3, false);
        TLRPC.Photo photo = webPage.photo;
        if (photo != null) {
            TLRPC.PhotoSize x = hf4.x(photo.sizes, 320, false, null, false);
            TLRPC.PhotoSize x2 = hf4.x(webPage.photo.sizes, bm.M(40.0f), false, null, false);
            if (x != null) {
                lf0Var.setRoundRadius(bm.M(4.0f));
                lf0Var.i(1, 0L, ws5.f(x, webPage.photo), ws5.f(x2, webPage.photo), webPage, "50_50", "50_50_b", null);
                lf0Var.setVisibility(0);
            } else {
                lf0Var.setVisibility(8);
            }
        } else {
            lf0Var.setVisibility(8);
        }
        ((LinearLayout) my3Var.b).setClickable(false);
    }

    public static void b(lf0 lf0Var, hu6 hu6Var) {
        if (hu6Var == null) {
            lf0Var.setVisibility(8);
            return;
        }
        int i = hu6Var.C;
        lf0Var.setVisibility(0);
        lf0Var.r();
        String str = hu6Var.c;
        if (str != null) {
            lf0Var.p(str, null, null);
        } else if (hu6Var.I != null) {
            if (hu6Var.b) {
                StringBuilder m = op9.m(i, "vthumb://", ":");
                m.append(hu6Var.I);
                lf0Var.p(m.toString(), null, null);
                return;
            }
            lf0Var.s(hu6Var.J, hu6Var.K, true);
            lf0Var.p("thumb://" + i + ":" + hu6Var.I, null, null);
        } else {
            lf0Var.setImageDrawable(null);
        }
    }

    public final String c(my3 my3Var) {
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
                sb.append(kh6.M0(2131745565, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                if (size2 == 1) {
                    r = gi3.k(i2, longValue);
                } else {
                    r = gi3.r(i2, longValue);
                }
                sb.append(r);
            }
        }
        String a0 = kh6.a0(null, null, 2131745103, sb.toString());
        qua quaVar = (qua) my3Var.e;
        if (quaVar.getMeasuredWidth() <= 0) {
            measuredWidth = bm.q.x - bm.M(140.0f);
        } else {
            measuredWidth = quaVar.getMeasuredWidth();
        }
        float f = measuredWidth;
        if (arrayList.size() <= 2 && quaVar.getPaint().measureText(a0) <= f) {
            return a0;
        }
        return kh6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
        if (i == dv7.y0 && this.x != null && i2 == this.c) {
            wn6 wn6Var = (wn6) objArr[0];
            for (int i3 = 0; i3 < wn6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) wn6Var.n(i3);
                if (webPage != null && webPage.id == this.x.id) {
                    if (webPage instanceof TLRPC.TL_webPageEmpty) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            uma umaVar = this.I;
                            if (umaVar != null) {
                                ((hj3) umaVar).h(0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.vma.e(java.lang.CharSequence, boolean):void");
    }

    public final lf0 f(int i) {
        lf0[] lf0VarArr;
        if (this.b == 1 && (lf0VarArr = (lf0[]) this.a[0].n) != null && i >= 0 && i < lf0VarArr.length && lf0VarArr[i].getVisibility() == 0) {
            return lf0VarArr[i];
        }
        return null;
    }

    public final void g(int i) {
        h(i);
        this.d = njc.h(k5.a(i).a).e();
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
        int i3 = dv7.y0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                dv7.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            dv7.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            dv7.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        boolean z;
        uma umaVar;
        hu6 hu6Var;
        hu6 hu6Var2;
        int i2;
        h(i);
        this.d = njc.h(k5.a(i).a).e();
        this.e = arrayList;
        this.h = false;
        hu6 hu6Var3 = null;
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
        my3[] my3VarArr = this.a;
        my3 my3Var = my3VarArr[0];
        qua quaVar = (qua) my3Var.e;
        lf0[] lf0VarArr = (lf0[]) my3Var.n;
        qua quaVar2 = (qua) my3Var.d;
        ((ImageView) my3Var.c).setImageResource(2131231117);
        ((ImageView) my3Var.c).setVisibility(0);
        ((lf0) my3Var.r).setVisibility(8);
        ((FrameLayout) my3Var.h).setVisibility(0);
        ((ImageView) my3Var.s).setVisibility(8);
        ((LinearLayout) my3Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList2.get(i5);
                i5++;
                if (((hu6) obj).b) {
                    i3++;
                } else {
                    i4++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                if (((hu6) arrayList2.get(0)).b) {
                    i2 = 2131745097;
                } else {
                    i2 = 2131745108;
                }
                quaVar2.l(kh6.M0(i2, null), false);
            } else if (i3 == 0) {
                quaVar2.l(kh6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i4 == 0) {
                quaVar2.l(kh6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                quaVar2.l(kh6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            quaVar.l(c(my3Var), false);
            lf0 lf0Var = lf0VarArr[0];
            if (arrayList2.size() > 0) {
                hu6Var = (hu6) arrayList2.get(0);
            } else {
                hu6Var = null;
            }
            b(lf0Var, hu6Var);
            lf0 lf0Var2 = lf0VarArr[1];
            if (arrayList2.size() > 1) {
                hu6Var2 = (hu6) arrayList2.get(1);
            } else {
                hu6Var2 = null;
            }
            b(lf0Var2, hu6Var2);
            lf0 lf0Var3 = lf0VarArr[2];
            if (arrayList2.size() > 2) {
                hu6Var3 = (hu6) arrayList2.get(2);
            }
            b(lf0Var3, hu6Var3);
        } else {
            quaVar2.l("", false);
            quaVar.l("", false);
            for (lf0 lf0Var4 : lf0VarArr) {
                lf0Var4.setVisibility(8);
            }
        }
        my3 my3Var2 = my3VarArr[0];
        String str = this.G;
        if (str != null) {
            ((qua) my3Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b != b2 && (umaVar = this.I) != null) {
            ((hj3) umaVar).h(b2);
        }
    }

    public final void j() {
        my3[] my3VarArr;
        jea jeaVar = this.H;
        if (jeaVar != null) {
            bm.r(jeaVar);
            this.H = null;
        }
        this.F = false;
        for (my3 my3Var : this.a) {
            qua quaVar = (qua) my3Var.e;
            quaVar.setAlpha(1.0f);
            quaVar.setScaleX(1.0f);
            quaVar.setScaleY(1.0f);
            ((qua) my3Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        my3[] my3VarArr = this.a;
        my3 my3Var = my3VarArr[0];
        my3 my3Var2 = my3VarArr[1];
        my3VarArr[0] = my3Var2;
        my3VarArr[1] = my3Var;
        my3Var2.getClass();
        my3VarArr[0].setVisibility(0);
        my3VarArr[0].setScaleX(0.8f);
        my3VarArr[0].setScaleY(0.8f);
        my3VarArr[0].setAlpha(0.0f);
        my3VarArr[0].setTranslationY(bm.M(20.0f));
        ViewPropertyAnimator translationY = my3VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        t63 t63Var = t63.h;
        js8.t(translationY, t63Var, 320L);
        my3 my3Var3 = my3VarArr[1];
        my3Var3.getClass();
        my3Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-bm.M(20.0f)).setInterpolator(t63Var).setDuration(320L).withEndAction(new jea(my3Var3, (byte) 4)).start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        dv7.f(this.c).b(this, dv7.y0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        dv7.f(this.c).n(this, dv7.y0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (my3 my3Var : this.a) {
            ((LinearLayout) my3Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(uma umaVar) {
        this.I = umaVar;
    }
}
