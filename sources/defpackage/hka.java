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
    public f1a H;
    public gka I;
    public final cy3[] a;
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
        this.a = new cy3[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            cy3[] cy3VarArr = this.a;
            if (i < cy3VarArr.length) {
                cy3VarArr[i] = new cy3(this, activity, stbVar);
                addView(this.a[i], tye.c(-1.0f, -1));
                i++;
            } else {
                cy3VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            }
        }
    }

    public static void a(cy3 cy3Var, TLRPC.WebPage webPage, String str) {
        af0 af0Var = (af0) cy3Var.r;
        ((ImageView) cy3Var.c).setImageResource(2131232212);
        ((ImageView) cy3Var.c).setVisibility(0);
        ((FrameLayout) cy3Var.h).setVisibility(8);
        ((ImageView) cy3Var.s).setVisibility(0);
        String str2 = webPage.site_name;
        if (str2 == null) {
            str2 = webPage.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((ura) cy3Var.d).l(str2, false);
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
        ((ura) cy3Var.e).l(str3, false);
        TLRPC.Photo photo = webPage.photo;
        if (photo != null) {
            TLRPC.PhotoSize x = qe4.x(photo.sizes, 320, false, null, false);
            TLRPC.PhotoSize x2 = qe4.x(webPage.photo.sizes, ol.M(40.0f), false, null, false);
            if (x != null) {
                af0Var.setRoundRadius(ol.M(4.0f));
                af0Var.i(1, 0L, dr5.f(x, webPage.photo), dr5.f(x2, webPage.photo), webPage, "50_50", "50_50_b", null);
                af0Var.setVisibility(0);
            } else {
                af0Var.setVisibility(8);
            }
        } else {
            af0Var.setVisibility(8);
        }
        ((LinearLayout) cy3Var.b).setClickable(false);
    }

    public static void b(af0 af0Var, ls6 ls6Var) {
        if (ls6Var == null) {
            af0Var.setVisibility(8);
            return;
        }
        int i = ls6Var.C;
        af0Var.setVisibility(0);
        af0Var.r();
        String str = ls6Var.c;
        if (str != null) {
            af0Var.p(str, null, null);
        } else if (ls6Var.I != null) {
            if (ls6Var.b) {
                StringBuilder m = dn9.m(i, "vthumb://", ":");
                m.append(ls6Var.I);
                af0Var.p(m.toString(), null, null);
                return;
            }
            af0Var.s(ls6Var.J, ls6Var.K, true);
            af0Var.p("thumb://" + i + ":" + ls6Var.I, null, null);
        } else {
            af0Var.setImageDrawable(null);
        }
    }

    public final String c(cy3 cy3Var) {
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
                sb.append(pf6.M0(2131745616, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                if (size2 == 1) {
                    r = uh3.k(i2, longValue);
                } else {
                    r = uh3.r(i2, longValue);
                }
                sb.append(r);
            }
        }
        String a0 = pf6.a0(null, null, 2131745154, sb.toString());
        ura uraVar = (ura) cy3Var.e;
        if (uraVar.getMeasuredWidth() <= 0) {
            measuredWidth = ol.q.x - ol.M(140.0f);
        } else {
            measuredWidth = uraVar.getMeasuredWidth();
        }
        float f = measuredWidth;
        if (arrayList.size() <= 2 && uraVar.getPaint().measureText(a0) <= f) {
            return a0;
        }
        return pf6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
            am6 am6Var = (am6) objArr[0];
            for (int i3 = 0; i3 < am6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) am6Var.n(i3);
                if (webPage != null && webPage.id == this.x.id) {
                    if (webPage instanceof TLRPC.TL_webPageEmpty) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            gka gkaVar = this.I;
                            if (gkaVar != null) {
                                ((wi3) gkaVar).f(0);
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

    public final af0 f(int i) {
        af0[] af0VarArr;
        if (this.b == 1 && (af0VarArr = (af0[]) this.a[0].n) != null && i >= 0 && i < af0VarArr.length && af0VarArr[i].getVisibility() == 0) {
            return af0VarArr[i];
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
        ls6 ls6Var;
        ls6 ls6Var2;
        int i2;
        h(i);
        this.d = ygc.h(k5.a(i).a).e();
        this.e = arrayList;
        this.h = false;
        ls6 ls6Var3 = null;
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
        cy3[] cy3VarArr = this.a;
        cy3 cy3Var = cy3VarArr[0];
        ura uraVar = (ura) cy3Var.e;
        af0[] af0VarArr = (af0[]) cy3Var.n;
        ura uraVar2 = (ura) cy3Var.d;
        ((ImageView) cy3Var.c).setImageResource(2131231117);
        ((ImageView) cy3Var.c).setVisibility(0);
        ((af0) cy3Var.r).setVisibility(8);
        ((FrameLayout) cy3Var.h).setVisibility(0);
        ((ImageView) cy3Var.s).setVisibility(8);
        ((LinearLayout) cy3Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList2.get(i5);
                i5++;
                if (((ls6) obj).b) {
                    i3++;
                } else {
                    i4++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                if (((ls6) arrayList2.get(0)).b) {
                    i2 = 2131745148;
                } else {
                    i2 = 2131745159;
                }
                uraVar2.l(pf6.M0(i2, null), false);
            } else if (i3 == 0) {
                uraVar2.l(pf6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i4 == 0) {
                uraVar2.l(pf6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                uraVar2.l(pf6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            uraVar.l(c(cy3Var), false);
            af0 af0Var = af0VarArr[0];
            if (arrayList2.size() > 0) {
                ls6Var = (ls6) arrayList2.get(0);
            } else {
                ls6Var = null;
            }
            b(af0Var, ls6Var);
            af0 af0Var2 = af0VarArr[1];
            if (arrayList2.size() > 1) {
                ls6Var2 = (ls6) arrayList2.get(1);
            } else {
                ls6Var2 = null;
            }
            b(af0Var2, ls6Var2);
            af0 af0Var3 = af0VarArr[2];
            if (arrayList2.size() > 2) {
                ls6Var3 = (ls6) arrayList2.get(2);
            }
            b(af0Var3, ls6Var3);
        } else {
            uraVar2.l("", false);
            uraVar.l("", false);
            for (af0 af0Var4 : af0VarArr) {
                af0Var4.setVisibility(8);
            }
        }
        cy3 cy3Var2 = cy3VarArr[0];
        String str = this.G;
        if (str != null) {
            ((ura) cy3Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b != b2 && (gkaVar = this.I) != null) {
            ((wi3) gkaVar).f(b2);
        }
    }

    public final void j() {
        cy3[] cy3VarArr;
        f1a f1aVar = this.H;
        if (f1aVar != null) {
            ol.r(f1aVar);
            this.H = null;
        }
        this.F = false;
        for (cy3 cy3Var : this.a) {
            ura uraVar = (ura) cy3Var.e;
            uraVar.setAlpha(1.0f);
            uraVar.setScaleX(1.0f);
            uraVar.setScaleY(1.0f);
            ((ura) cy3Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        cy3[] cy3VarArr = this.a;
        cy3 cy3Var = cy3VarArr[0];
        cy3 cy3Var2 = cy3VarArr[1];
        cy3VarArr[0] = cy3Var2;
        cy3VarArr[1] = cy3Var;
        cy3Var2.getClass();
        cy3VarArr[0].setVisibility(0);
        cy3VarArr[0].setScaleX(0.8f);
        cy3VarArr[0].setScaleY(0.8f);
        cy3VarArr[0].setAlpha(0.0f);
        cy3VarArr[0].setTranslationY(ol.M(20.0f));
        ViewPropertyAnimator translationY = cy3VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        j63 j63Var = j63.h;
        op8.t(translationY, j63Var, 320L);
        cy3 cy3Var3 = cy3VarArr[1];
        cy3Var3.getClass();
        cy3Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-ol.M(20.0f)).setInterpolator(j63Var).setDuration(320L).withEndAction(new f1a(cy3Var3, (byte) 23)).start();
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
        for (cy3 cy3Var : this.a) {
            ((LinearLayout) cy3Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(gka gkaVar) {
        this.I = gkaVar;
    }
}
