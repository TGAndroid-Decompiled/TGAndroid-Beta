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
public final class fha extends FrameLayout implements ap7 {
    public static final int J = 0;
    public int E;
    public boolean F;
    public String G;
    public jz9 H;
    public eha I;
    public final hw3[] a;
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

    public fha(Activity activity, kqb kqbVar) {
        super(activity);
        this.a = new hw3[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            hw3[] hw3VarArr = this.a;
            if (i < hw3VarArr.length) {
                hw3VarArr[i] = new hw3(this, activity, kqbVar);
                addView(this.a[i], que.c(-1.0f, -1));
                i++;
            } else {
                hw3VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            }
        }
    }

    public static void a(hw3 hw3Var, TLRPC.WebPage webPage, String str) {
        de0 de0Var = (de0) hw3Var.r;
        ((ImageView) hw3Var.c).setImageResource(2131232212);
        ((ImageView) hw3Var.c).setVisibility(0);
        ((FrameLayout) hw3Var.h).setVisibility(8);
        ((ImageView) hw3Var.s).setVisibility(0);
        String str2 = webPage.site_name;
        if (str2 == null) {
            str2 = webPage.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((qoa) hw3Var.d).l(str2, false);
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
        ((qoa) hw3Var.e).l(str3, false);
        TLRPC.Photo photo = webPage.photo;
        if (photo != null) {
            TLRPC.PhotoSize x = tc4.x(photo.sizes, 320, false, null, false);
            TLRPC.PhotoSize x2 = tc4.x(webPage.photo.sizes, gl.M(40.0f), false, null, false);
            if (x != null) {
                de0Var.setRoundRadius(gl.M(4.0f));
                de0Var.h(1, 0L, io5.f(x, webPage.photo), io5.f(x2, webPage.photo), webPage, "50_50", "50_50_b", null);
                de0Var.setVisibility(0);
            } else {
                de0Var.setVisibility(8);
            }
        } else {
            de0Var.setVisibility(8);
        }
        ((LinearLayout) hw3Var.b).setClickable(false);
    }

    public static void b(de0 de0Var, rp6 rp6Var) {
        if (rp6Var == null) {
            de0Var.setVisibility(8);
            return;
        }
        int i = rp6Var.C;
        String str = rp6Var.I;
        de0Var.setVisibility(0);
        de0Var.r();
        String str2 = rp6Var.c;
        if (str2 != null) {
            de0Var.p(str2, null, null);
        } else if (str != null) {
            if (rp6Var.b) {
                de0Var.p(a2f.d("vthumb://", i, ":", str), null, null);
                return;
            }
            de0Var.s(rp6Var.J, rp6Var.K, true);
            de0Var.p("thumb://" + i + ":" + str, null, null);
        } else {
            de0Var.setImageDrawable(null);
        }
    }

    public final String c(hw3 hw3Var) {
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
                sb.append(sc6.M0(2131745621, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                if (size2 == 1) {
                    r = fg3.k(i2, longValue);
                } else {
                    r = fg3.r(i2, longValue);
                }
                sb.append(r);
            }
        }
        String a0 = sc6.a0(null, null, 2131745159, sb.toString());
        qoa qoaVar = (qoa) hw3Var.e;
        if (qoaVar.getMeasuredWidth() <= 0) {
            measuredWidth = gl.q.x - gl.M(140.0f);
        } else {
            measuredWidth = qoaVar.getMeasuredWidth();
        }
        float f = measuredWidth;
        if (arrayList.size() <= 2 && qoaVar.getPaint().measureText(a0) <= f) {
            return a0;
        }
        return sc6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
        if (i == ep7.w0 && this.x != null && i2 == this.c) {
            ej6 ej6Var = (ej6) objArr[0];
            for (int i3 = 0; i3 < ej6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) ej6Var.n(i3);
                if (webPage != null && webPage.id == this.x.id) {
                    if (webPage instanceof TLRPC.TL_webPageEmpty) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            eha ehaVar = this.I;
                            if (ehaVar != null) {
                                ((gh3) ehaVar).g(0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.fha.e(java.lang.CharSequence, boolean):void");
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
        this.d = pdc.h(k5.a(i).a).e();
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
        int i3 = ep7.w0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                ep7.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            ep7.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            ep7.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        boolean z;
        eha ehaVar;
        rp6 rp6Var;
        rp6 rp6Var2;
        int i2;
        h(i);
        this.d = pdc.h(k5.a(i).a).e();
        this.e = arrayList;
        this.h = false;
        rp6 rp6Var3 = null;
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
        hw3[] hw3VarArr = this.a;
        hw3 hw3Var = hw3VarArr[0];
        qoa qoaVar = (qoa) hw3Var.e;
        de0[] de0VarArr = (de0[]) hw3Var.n;
        qoa qoaVar2 = (qoa) hw3Var.d;
        ((ImageView) hw3Var.c).setImageResource(2131231117);
        ((ImageView) hw3Var.c).setVisibility(0);
        ((de0) hw3Var.r).setVisibility(8);
        ((FrameLayout) hw3Var.h).setVisibility(0);
        ((ImageView) hw3Var.s).setVisibility(8);
        ((LinearLayout) hw3Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList2.get(i5);
                i5++;
                if (((rp6) obj).b) {
                    i3++;
                } else {
                    i4++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                if (((rp6) arrayList2.get(0)).b) {
                    i2 = 2131745153;
                } else {
                    i2 = 2131745164;
                }
                qoaVar2.l(sc6.M0(i2, null), false);
            } else if (i3 == 0) {
                qoaVar2.l(sc6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i4 == 0) {
                qoaVar2.l(sc6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                qoaVar2.l(sc6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            qoaVar.l(c(hw3Var), false);
            de0 de0Var = de0VarArr[0];
            if (arrayList2.size() > 0) {
                rp6Var = (rp6) arrayList2.get(0);
            } else {
                rp6Var = null;
            }
            b(de0Var, rp6Var);
            de0 de0Var2 = de0VarArr[1];
            if (arrayList2.size() > 1) {
                rp6Var2 = (rp6) arrayList2.get(1);
            } else {
                rp6Var2 = null;
            }
            b(de0Var2, rp6Var2);
            de0 de0Var3 = de0VarArr[2];
            if (arrayList2.size() > 2) {
                rp6Var3 = (rp6) arrayList2.get(2);
            }
            b(de0Var3, rp6Var3);
        } else {
            qoaVar2.l("", false);
            qoaVar.l("", false);
            for (de0 de0Var4 : de0VarArr) {
                de0Var4.setVisibility(8);
            }
        }
        hw3 hw3Var2 = hw3VarArr[0];
        String str = this.G;
        if (str != null) {
            ((qoa) hw3Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b != b2 && (ehaVar = this.I) != null) {
            ((gh3) ehaVar).g(b2);
        }
    }

    public final void j() {
        hw3[] hw3VarArr;
        jz9 jz9Var = this.H;
        if (jz9Var != null) {
            gl.r(jz9Var);
            this.H = null;
        }
        this.F = false;
        for (hw3 hw3Var : this.a) {
            qoa qoaVar = (qoa) hw3Var.e;
            qoaVar.setAlpha(1.0f);
            qoaVar.setScaleX(1.0f);
            qoaVar.setScaleY(1.0f);
            ((qoa) hw3Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        hw3[] hw3VarArr = this.a;
        hw3 hw3Var = hw3VarArr[0];
        hw3 hw3Var2 = hw3VarArr[1];
        hw3VarArr[0] = hw3Var2;
        hw3VarArr[1] = hw3Var;
        hw3Var2.getClass();
        hw3VarArr[0].setVisibility(0);
        hw3VarArr[0].setScaleX(0.8f);
        hw3VarArr[0].setScaleY(0.8f);
        hw3VarArr[0].setAlpha(0.0f);
        hw3VarArr[0].setTranslationY(gl.M(20.0f));
        ViewPropertyAnimator translationY = hw3VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        t43 t43Var = t43.h;
        km8.t(translationY, t43Var, 320L);
        hw3 hw3Var3 = hw3VarArr[1];
        hw3Var3.getClass();
        hw3Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-gl.M(20.0f)).setInterpolator(t43Var).setDuration(320L).withEndAction(new jz9(hw3Var3, (byte) 20)).start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ep7.f(this.c).b(this, ep7.w0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ep7.f(this.c).n(this, ep7.w0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (hw3 hw3Var : this.a) {
            ((LinearLayout) hw3Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(eha ehaVar) {
        this.I = ehaVar;
    }
}
