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
public final class coa extends FrameLayout implements ov7 {
    public static final int J = 0;
    public int E;
    public boolean F;
    public String G;
    public afa H;
    public boa I;
    public final bz3[] a;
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

    public coa(Activity activity, ayb aybVar) {
        super(activity);
        this.a = new bz3[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            bz3[] bz3VarArr = this.a;
            if (i < bz3VarArr.length) {
                bz3VarArr[i] = new bz3(this, activity, aybVar);
                addView(this.a[i], j3f.c(-1.0f, -1));
                i++;
            } else {
                bz3VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            }
        }
    }

    public static void a(bz3 bz3Var, TLRPC.WebPage webPage, String str) {
        mf0 mf0Var = (mf0) bz3Var.r;
        ((ImageView) bz3Var.c).setImageResource(2131232214);
        ((ImageView) bz3Var.c).setVisibility(0);
        ((FrameLayout) bz3Var.h).setVisibility(8);
        ((ImageView) bz3Var.s).setVisibility(0);
        String str2 = webPage.site_name;
        if (str2 == null) {
            str2 = webPage.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((wva) bz3Var.d).l(str2, false);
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
        ((wva) bz3Var.e).l(str3, false);
        TLRPC.Photo photo = webPage.photo;
        if (photo != null) {
            TLRPC.PhotoSize x = xf4.x(photo.sizes, 320, false, null, false);
            TLRPC.PhotoSize x2 = xf4.x(webPage.photo.sizes, bm.M(40.0f), false, null, false);
            if (x != null) {
                mf0Var.setRoundRadius(bm.M(4.0f));
                mf0Var.h(1, 0L, tt5.f(x, webPage.photo), tt5.f(x2, webPage.photo), webPage, "50_50", "50_50_b", null);
                mf0Var.setVisibility(0);
            } else {
                mf0Var.setVisibility(8);
            }
        } else {
            mf0Var.setVisibility(8);
        }
        ((LinearLayout) bz3Var.b).setClickable(false);
    }

    public static void b(mf0 mf0Var, uu6 uu6Var) {
        if (uu6Var == null) {
            mf0Var.setVisibility(8);
            return;
        }
        int i = uu6Var.C;
        mf0Var.setVisibility(0);
        mf0Var.r();
        String str = uu6Var.c;
        if (str != null) {
            mf0Var.p(str, null, null);
        } else if (uu6Var.I != null) {
            if (uu6Var.b) {
                StringBuilder l = qs9.l(i, "vthumb://", ":");
                l.append(uu6Var.I);
                mf0Var.p(l.toString(), null, null);
                return;
            }
            mf0Var.s(uu6Var.J, uu6Var.K, true);
            mf0Var.p("thumb://" + i + ":" + uu6Var.I, null, null);
        } else {
            mf0Var.setImageDrawable(null);
        }
    }

    public final String c(bz3 bz3Var) {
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
                sb.append(ii6.M0(2131745541, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                if (size2 == 1) {
                    r = si3.k(i2, longValue);
                } else {
                    r = si3.r(i2, longValue);
                }
                sb.append(r);
            }
        }
        String a0 = ii6.a0(null, null, 2131745073, sb.toString());
        wva wvaVar = (wva) bz3Var.e;
        if (wvaVar.getMeasuredWidth() <= 0) {
            measuredWidth = bm.q.x - bm.M(140.0f);
        } else {
            measuredWidth = wvaVar.getMeasuredWidth();
        }
        float f = measuredWidth;
        if (arrayList.size() <= 2 && wvaVar.getPaint().measureText(a0) <= f) {
            return a0;
        }
        return ii6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
        if (i == sv7.y0 && this.x != null && i2 == this.c) {
            uo6 uo6Var = (uo6) objArr[0];
            for (int i3 = 0; i3 < uo6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) uo6Var.n(i3);
                if (webPage != null && webPage.id == this.x.id) {
                    if (webPage instanceof TLRPC.TL_webPageEmpty) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            boa boaVar = this.I;
                            if (boaVar != null) {
                                ((tj3) boaVar).f(0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.coa.e(java.lang.CharSequence, boolean):void");
    }

    public final mf0 f(int i) {
        mf0[] mf0VarArr;
        if (this.b == 1 && (mf0VarArr = (mf0[]) this.a[0].n) != null && i >= 0 && i < mf0VarArr.length && mf0VarArr[i].getVisibility() == 0) {
            return mf0VarArr[i];
        }
        return null;
    }

    public final void g(int i) {
        h(i);
        this.d = glc.h(k5.a(i).a).e();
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
        int i3 = sv7.y0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                sv7.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            sv7.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            sv7.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        boolean z;
        boa boaVar;
        uu6 uu6Var;
        uu6 uu6Var2;
        int i2;
        h(i);
        this.d = glc.h(k5.a(i).a).e();
        this.e = arrayList;
        this.h = false;
        uu6 uu6Var3 = null;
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
        bz3[] bz3VarArr = this.a;
        bz3 bz3Var = bz3VarArr[0];
        wva wvaVar = (wva) bz3Var.e;
        mf0[] mf0VarArr = (mf0[]) bz3Var.n;
        wva wvaVar2 = (wva) bz3Var.d;
        ((ImageView) bz3Var.c).setImageResource(2131231117);
        ((ImageView) bz3Var.c).setVisibility(0);
        ((mf0) bz3Var.r).setVisibility(8);
        ((FrameLayout) bz3Var.h).setVisibility(0);
        ((ImageView) bz3Var.s).setVisibility(8);
        ((LinearLayout) bz3Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList2.get(i5);
                i5++;
                if (((uu6) obj).b) {
                    i3++;
                } else {
                    i4++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                if (((uu6) arrayList2.get(0)).b) {
                    i2 = 2131745067;
                } else {
                    i2 = 2131745078;
                }
                wvaVar2.l(ii6.M0(i2, null), false);
            } else if (i3 == 0) {
                wvaVar2.l(ii6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i4 == 0) {
                wvaVar2.l(ii6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                wvaVar2.l(ii6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            wvaVar.l(c(bz3Var), false);
            mf0 mf0Var = mf0VarArr[0];
            if (arrayList2.size() > 0) {
                uu6Var = (uu6) arrayList2.get(0);
            } else {
                uu6Var = null;
            }
            b(mf0Var, uu6Var);
            mf0 mf0Var2 = mf0VarArr[1];
            if (arrayList2.size() > 1) {
                uu6Var2 = (uu6) arrayList2.get(1);
            } else {
                uu6Var2 = null;
            }
            b(mf0Var2, uu6Var2);
            mf0 mf0Var3 = mf0VarArr[2];
            if (arrayList2.size() > 2) {
                uu6Var3 = (uu6) arrayList2.get(2);
            }
            b(mf0Var3, uu6Var3);
        } else {
            wvaVar2.l("", false);
            wvaVar.l("", false);
            for (mf0 mf0Var4 : mf0VarArr) {
                mf0Var4.setVisibility(8);
            }
        }
        bz3 bz3Var2 = bz3VarArr[0];
        String str = this.G;
        if (str != null) {
            ((wva) bz3Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b != b2 && (boaVar = this.I) != null) {
            ((tj3) boaVar).f(b2);
        }
    }

    public final void j() {
        bz3[] bz3VarArr;
        afa afaVar = this.H;
        if (afaVar != null) {
            bm.r(afaVar);
            this.H = null;
        }
        this.F = false;
        for (bz3 bz3Var : this.a) {
            wva wvaVar = (wva) bz3Var.e;
            wvaVar.setAlpha(1.0f);
            wvaVar.setScaleX(1.0f);
            wvaVar.setScaleY(1.0f);
            ((wva) bz3Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        bz3[] bz3VarArr = this.a;
        bz3 bz3Var = bz3VarArr[0];
        bz3 bz3Var2 = bz3VarArr[1];
        bz3VarArr[0] = bz3Var2;
        bz3VarArr[1] = bz3Var;
        bz3Var2.getClass();
        bz3VarArr[0].setVisibility(0);
        bz3VarArr[0].setScaleX(0.8f);
        bz3VarArr[0].setScaleY(0.8f);
        bz3VarArr[0].setAlpha(0.0f);
        bz3VarArr[0].setTranslationY(bm.M(20.0f));
        ViewPropertyAnimator translationY = bz3VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        f73 f73Var = f73.h;
        dt8.u(translationY, f73Var, 320L);
        bz3 bz3Var3 = bz3VarArr[1];
        bz3Var3.getClass();
        bz3Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-bm.M(20.0f)).setInterpolator(f73Var).setDuration(320L).withEndAction(new afa(bz3Var3, (byte) 5)).start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        sv7.f(this.c).b(this, sv7.y0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        sv7.f(this.c).n(this, sv7.y0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (bz3 bz3Var : this.a) {
            ((LinearLayout) bz3Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(boa boaVar) {
        this.I = boaVar;
    }
}
