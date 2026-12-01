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
public final class rja extends FrameLayout implements kr7 {
    public static final int J = 0;
    public int E;
    public boolean F;
    public String G;
    public n0a H;
    public qja I;
    public final ix3[] a;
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

    public rja(Activity activity, atb atbVar) {
        super(activity);
        this.a = new ix3[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            ix3[] ix3VarArr = this.a;
            if (i < ix3VarArr.length) {
                ix3VarArr[i] = new ix3(this, activity, atbVar);
                addView(this.a[i], vxe.c(-1.0f, -1));
                i++;
            } else {
                ix3VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            }
        }
    }

    public static void a(ix3 ix3Var, TLRPC.WebPage webPage, String str) {
        ne0 ne0Var = (ne0) ix3Var.r;
        ((ImageView) ix3Var.c).setImageResource(2131232212);
        ((ImageView) ix3Var.c).setVisibility(0);
        ((FrameLayout) ix3Var.h).setVisibility(8);
        ((ImageView) ix3Var.s).setVisibility(0);
        String str2 = webPage.site_name;
        if (str2 == null) {
            str2 = webPage.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((era) ix3Var.d).l(str2, false);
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
        ((era) ix3Var.e).l(str3, false);
        TLRPC.Photo photo = webPage.photo;
        if (photo != null) {
            TLRPC.PhotoSize x = ud4.x(photo.sizes, 320, false, null, false);
            TLRPC.PhotoSize x2 = ud4.x(webPage.photo.sizes, gl.M(40.0f), false, null, false);
            if (x != null) {
                ne0Var.setRoundRadius(gl.M(4.0f));
                ne0Var.i(1, 0L, iq5.f(x, webPage.photo), iq5.f(x2, webPage.photo), webPage, "50_50", "50_50_b", null);
                ne0Var.setVisibility(0);
            } else {
                ne0Var.setVisibility(8);
            }
        } else {
            ne0Var.setVisibility(8);
        }
        ((LinearLayout) ix3Var.b).setClickable(false);
    }

    public static void b(ne0 ne0Var, rr6 rr6Var) {
        if (rr6Var == null) {
            ne0Var.setVisibility(8);
            return;
        }
        int i = rr6Var.C;
        ne0Var.setVisibility(0);
        ne0Var.r();
        String str = rr6Var.c;
        if (str != null) {
            ne0Var.p(str, null, null);
        } else if (rr6Var.I != null) {
            if (rr6Var.b) {
                StringBuilder l = nm9.l(i, "vthumb://", ":");
                l.append(rr6Var.I);
                ne0Var.p(l.toString(), null, null);
                return;
            }
            ne0Var.s(rr6Var.J, rr6Var.K, true);
            ne0Var.p("thumb://" + i + ":" + rr6Var.I, null, null);
        } else {
            ne0Var.setImageDrawable(null);
        }
    }

    public final String c(ix3 ix3Var) {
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
                sb.append(ue6.M0(2131745619, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                if (size2 == 1) {
                    r = bh3.k(i2, longValue);
                } else {
                    r = bh3.r(i2, longValue);
                }
                sb.append(r);
            }
        }
        String a0 = ue6.a0(null, null, 2131745157, sb.toString());
        era eraVar = (era) ix3Var.e;
        if (eraVar.getMeasuredWidth() <= 0) {
            measuredWidth = gl.q.x - gl.M(140.0f);
        } else {
            measuredWidth = eraVar.getMeasuredWidth();
        }
        float f = measuredWidth;
        if (arrayList.size() <= 2 && eraVar.getPaint().measureText(a0) <= f) {
            return a0;
        }
        return ue6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
        if (i == or7.w0 && this.x != null && i2 == this.c) {
            fl6 fl6Var = (fl6) objArr[0];
            for (int i3 = 0; i3 < fl6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) fl6Var.n(i3);
                if (webPage != null && webPage.id == this.x.id) {
                    if (webPage instanceof TLRPC.TL_webPageEmpty) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            qja qjaVar = this.I;
                            if (qjaVar != null) {
                                ((di3) qjaVar).f(0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rja.e(java.lang.CharSequence, boolean):void");
    }

    public final ne0 f(int i) {
        ne0[] ne0VarArr;
        if (this.b == 1 && (ne0VarArr = (ne0[]) this.a[0].n) != null && i >= 0 && i < ne0VarArr.length && ne0VarArr[i].getVisibility() == 0) {
            return ne0VarArr[i];
        }
        return null;
    }

    public final void g(int i) {
        h(i);
        this.d = dgc.h(k5.a(i).a).e();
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
        int i3 = or7.w0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                or7.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            or7.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            or7.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        boolean z;
        qja qjaVar;
        rr6 rr6Var;
        rr6 rr6Var2;
        int i2;
        h(i);
        this.d = dgc.h(k5.a(i).a).e();
        this.e = arrayList;
        this.h = false;
        rr6 rr6Var3 = null;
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
        ix3[] ix3VarArr = this.a;
        ix3 ix3Var = ix3VarArr[0];
        era eraVar = (era) ix3Var.e;
        ne0[] ne0VarArr = (ne0[]) ix3Var.n;
        era eraVar2 = (era) ix3Var.d;
        ((ImageView) ix3Var.c).setImageResource(2131231117);
        ((ImageView) ix3Var.c).setVisibility(0);
        ((ne0) ix3Var.r).setVisibility(8);
        ((FrameLayout) ix3Var.h).setVisibility(0);
        ((ImageView) ix3Var.s).setVisibility(8);
        ((LinearLayout) ix3Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList2.get(i5);
                i5++;
                if (((rr6) obj).b) {
                    i3++;
                } else {
                    i4++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                if (((rr6) arrayList2.get(0)).b) {
                    i2 = 2131745151;
                } else {
                    i2 = 2131745162;
                }
                eraVar2.l(ue6.M0(i2, null), false);
            } else if (i3 == 0) {
                eraVar2.l(ue6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i4 == 0) {
                eraVar2.l(ue6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                eraVar2.l(ue6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            eraVar.l(c(ix3Var), false);
            ne0 ne0Var = ne0VarArr[0];
            if (arrayList2.size() > 0) {
                rr6Var = (rr6) arrayList2.get(0);
            } else {
                rr6Var = null;
            }
            b(ne0Var, rr6Var);
            ne0 ne0Var2 = ne0VarArr[1];
            if (arrayList2.size() > 1) {
                rr6Var2 = (rr6) arrayList2.get(1);
            } else {
                rr6Var2 = null;
            }
            b(ne0Var2, rr6Var2);
            ne0 ne0Var3 = ne0VarArr[2];
            if (arrayList2.size() > 2) {
                rr6Var3 = (rr6) arrayList2.get(2);
            }
            b(ne0Var3, rr6Var3);
        } else {
            eraVar2.l("", false);
            eraVar.l("", false);
            for (ne0 ne0Var4 : ne0VarArr) {
                ne0Var4.setVisibility(8);
            }
        }
        ix3 ix3Var2 = ix3VarArr[0];
        String str = this.G;
        if (str != null) {
            ((era) ix3Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b != b2 && (qjaVar = this.I) != null) {
            ((di3) qjaVar).f(b2);
        }
    }

    public final void j() {
        ix3[] ix3VarArr;
        n0a n0aVar = this.H;
        if (n0aVar != null) {
            gl.r(n0aVar);
            this.H = null;
        }
        this.F = false;
        for (ix3 ix3Var : this.a) {
            era eraVar = (era) ix3Var.e;
            eraVar.setAlpha(1.0f);
            eraVar.setScaleX(1.0f);
            eraVar.setScaleY(1.0f);
            ((era) ix3Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        ix3[] ix3VarArr = this.a;
        ix3 ix3Var = ix3VarArr[0];
        ix3 ix3Var2 = ix3VarArr[1];
        ix3VarArr[0] = ix3Var2;
        ix3VarArr[1] = ix3Var;
        ix3Var2.getClass();
        ix3VarArr[0].setVisibility(0);
        ix3VarArr[0].setScaleX(0.8f);
        ix3VarArr[0].setScaleY(0.8f);
        ix3VarArr[0].setAlpha(0.0f);
        ix3VarArr[0].setTranslationY(gl.M(20.0f));
        ViewPropertyAnimator translationY = ix3VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        q53 q53Var = q53.h;
        zo8.t(translationY, q53Var, 320L);
        ix3 ix3Var3 = ix3VarArr[1];
        ix3Var3.getClass();
        ix3Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-gl.M(20.0f)).setInterpolator(q53Var).setDuration(320L).withEndAction(new n0a(ix3Var3, (byte) 24)).start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        or7.f(this.c).b(this, or7.w0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        or7.f(this.c).n(this, or7.w0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (ix3 ix3Var : this.a) {
            ((LinearLayout) ix3Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(qja qjaVar) {
        this.I = qjaVar;
    }
}
