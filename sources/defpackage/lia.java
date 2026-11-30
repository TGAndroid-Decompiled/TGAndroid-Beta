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
public final class lia extends FrameLayout implements hq7 {
    public static final int J = 0;
    public int E;
    public boolean F;
    public String G;
    public q0a H;
    public kia I;
    public final kw3[] a;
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

    public lia(Activity activity, trb trbVar) {
        super(activity);
        this.a = new kw3[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            kw3[] kw3VarArr = this.a;
            if (i < kw3VarArr.length) {
                kw3VarArr[i] = new kw3(this, activity, trbVar);
                addView(this.a[i], rwe.c(-1.0f, -1));
                i++;
            } else {
                kw3VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            }
        }
    }

    public static void a(kw3 kw3Var, TLRPC.WebPage webPage, String str) {
        de0 de0Var = (de0) kw3Var.r;
        ((ImageView) kw3Var.c).setImageResource(2131232212);
        ((ImageView) kw3Var.c).setVisibility(0);
        ((FrameLayout) kw3Var.h).setVisibility(8);
        ((ImageView) kw3Var.s).setVisibility(0);
        String str2 = webPage.site_name;
        if (str2 == null) {
            str2 = webPage.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((xpa) kw3Var.d).l(str2, false);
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
        ((xpa) kw3Var.e).l(str3, false);
        TLRPC.Photo photo = webPage.photo;
        if (photo != null) {
            TLRPC.PhotoSize x = zc4.x(photo.sizes, 320, false, null, false);
            TLRPC.PhotoSize x2 = zc4.x(webPage.photo.sizes, hl.M(40.0f), false, null, false);
            if (x != null) {
                de0Var.setRoundRadius(hl.M(4.0f));
                de0Var.i(1, 0L, mp5.f(x, webPage.photo), mp5.f(x2, webPage.photo), webPage, "50_50", "50_50_b", null);
                de0Var.setVisibility(0);
            } else {
                de0Var.setVisibility(8);
            }
        } else {
            de0Var.setVisibility(8);
        }
        ((LinearLayout) kw3Var.b).setClickable(false);
    }

    public static void b(de0 de0Var, uq6 uq6Var) {
        if (uq6Var == null) {
            de0Var.setVisibility(8);
            return;
        }
        int i = uq6Var.C;
        de0Var.setVisibility(0);
        de0Var.r();
        String str = uq6Var.c;
        if (str != null) {
            de0Var.p(str, null, null);
        } else if (uq6Var.I != null) {
            if (uq6Var.b) {
                StringBuilder l = jl9.l(i, "vthumb://", ":");
                l.append(uq6Var.I);
                de0Var.p(l.toString(), null, null);
                return;
            }
            de0Var.s(uq6Var.J, uq6Var.K, true);
            de0Var.p("thumb://" + i + ":" + uq6Var.I, null, null);
        } else {
            de0Var.setImageDrawable(null);
        }
    }

    public final String c(kw3 kw3Var) {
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
                sb.append(xd6.M0(2131745621, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                if (size2 == 1) {
                    r = ig3.k(i2, longValue);
                } else {
                    r = ig3.r(i2, longValue);
                }
                sb.append(r);
            }
        }
        String a0 = xd6.a0(null, null, 2131745159, sb.toString());
        xpa xpaVar = (xpa) kw3Var.e;
        if (xpaVar.getMeasuredWidth() <= 0) {
            measuredWidth = hl.q.x - hl.M(140.0f);
        } else {
            measuredWidth = xpaVar.getMeasuredWidth();
        }
        float f = measuredWidth;
        if (arrayList.size() <= 2 && xpaVar.getPaint().measureText(a0) <= f) {
            return a0;
        }
        return xd6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
        if (i == lq7.w0 && this.x != null && i2 == this.c) {
            ik6 ik6Var = (ik6) objArr[0];
            for (int i3 = 0; i3 < ik6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) ik6Var.n(i3);
                if (webPage != null && webPage.id == this.x.id) {
                    if (webPage instanceof TLRPC.TL_webPageEmpty) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            kia kiaVar = this.I;
                            if (kiaVar != null) {
                                ((jh3) kiaVar).f(0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.lia.e(java.lang.CharSequence, boolean):void");
    }

    public final de0 f(int i) {
        de0[] de0VarArr;
        if (this.b == 1 && (de0VarArr = (de0[]) this.a[0].n) != null && i >= 0 && i < de0VarArr.length && de0VarArr[i].getVisibility() == 0) {
            return de0VarArr[i];
        }
        return null;
    }

    public final void g(int i) {
        h(i);
        this.d = wec.h(k5.a(i).a).e();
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
        int i3 = lq7.w0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                lq7.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            lq7.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            lq7.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        boolean z;
        kia kiaVar;
        uq6 uq6Var;
        uq6 uq6Var2;
        int i2;
        h(i);
        this.d = wec.h(k5.a(i).a).e();
        this.e = arrayList;
        this.h = false;
        uq6 uq6Var3 = null;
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
        kw3[] kw3VarArr = this.a;
        kw3 kw3Var = kw3VarArr[0];
        xpa xpaVar = (xpa) kw3Var.e;
        de0[] de0VarArr = (de0[]) kw3Var.n;
        xpa xpaVar2 = (xpa) kw3Var.d;
        ((ImageView) kw3Var.c).setImageResource(2131231117);
        ((ImageView) kw3Var.c).setVisibility(0);
        ((de0) kw3Var.r).setVisibility(8);
        ((FrameLayout) kw3Var.h).setVisibility(0);
        ((ImageView) kw3Var.s).setVisibility(8);
        ((LinearLayout) kw3Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList2.get(i5);
                i5++;
                if (((uq6) obj).b) {
                    i3++;
                } else {
                    i4++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                if (((uq6) arrayList2.get(0)).b) {
                    i2 = 2131745153;
                } else {
                    i2 = 2131745164;
                }
                xpaVar2.l(xd6.M0(i2, null), false);
            } else if (i3 == 0) {
                xpaVar2.l(xd6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i4 == 0) {
                xpaVar2.l(xd6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                xpaVar2.l(xd6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            xpaVar.l(c(kw3Var), false);
            de0 de0Var = de0VarArr[0];
            if (arrayList2.size() > 0) {
                uq6Var = (uq6) arrayList2.get(0);
            } else {
                uq6Var = null;
            }
            b(de0Var, uq6Var);
            de0 de0Var2 = de0VarArr[1];
            if (arrayList2.size() > 1) {
                uq6Var2 = (uq6) arrayList2.get(1);
            } else {
                uq6Var2 = null;
            }
            b(de0Var2, uq6Var2);
            de0 de0Var3 = de0VarArr[2];
            if (arrayList2.size() > 2) {
                uq6Var3 = (uq6) arrayList2.get(2);
            }
            b(de0Var3, uq6Var3);
        } else {
            xpaVar2.l("", false);
            xpaVar.l("", false);
            for (de0 de0Var4 : de0VarArr) {
                de0Var4.setVisibility(8);
            }
        }
        kw3 kw3Var2 = kw3VarArr[0];
        String str = this.G;
        if (str != null) {
            ((xpa) kw3Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b != b2 && (kiaVar = this.I) != null) {
            ((jh3) kiaVar).f(b2);
        }
    }

    public final void j() {
        kw3[] kw3VarArr;
        q0a q0aVar = this.H;
        if (q0aVar != null) {
            hl.r(q0aVar);
            this.H = null;
        }
        this.F = false;
        for (kw3 kw3Var : this.a) {
            xpa xpaVar = (xpa) kw3Var.e;
            xpaVar.setAlpha(1.0f);
            xpaVar.setScaleX(1.0f);
            xpaVar.setScaleY(1.0f);
            ((xpa) kw3Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        kw3[] kw3VarArr = this.a;
        kw3 kw3Var = kw3VarArr[0];
        kw3 kw3Var2 = kw3VarArr[1];
        kw3VarArr[0] = kw3Var2;
        kw3VarArr[1] = kw3Var;
        kw3Var2.getClass();
        kw3VarArr[0].setVisibility(0);
        kw3VarArr[0].setScaleX(0.8f);
        kw3VarArr[0].setScaleY(0.8f);
        kw3VarArr[0].setAlpha(0.0f);
        kw3VarArr[0].setTranslationY(hl.M(20.0f));
        ViewPropertyAnimator translationY = kw3VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        v43 v43Var = v43.h;
        tn8.t(translationY, v43Var, 320L);
        kw3 kw3Var3 = kw3VarArr[1];
        kw3Var3.getClass();
        kw3Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-hl.M(20.0f)).setInterpolator(v43Var).setDuration(320L).withEndAction(new q0a(kw3Var3, (byte) 20)).start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        lq7.f(this.c).b(this, lq7.w0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        lq7.f(this.c).n(this, lq7.w0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (kw3 kw3Var : this.a) {
            ((LinearLayout) kw3Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(kia kiaVar) {
        this.I = kiaVar;
    }
}
