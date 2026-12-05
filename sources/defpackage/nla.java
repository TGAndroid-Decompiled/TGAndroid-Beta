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
public final class nla extends FrameLayout implements nt7 {
    public static final int J = 0;
    public int E;
    public boolean F;
    public String G;
    public ax9 H;
    public mla I;
    public final ey3[] a;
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

    public nla(Activity activity, hvb hvbVar) {
        super(activity);
        this.a = new ey3[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            ey3[] ey3VarArr = this.a;
            if (i < ey3VarArr.length) {
                ey3VarArr[i] = new ey3(this, activity, hvbVar);
                addView(this.a[i], j0f.c(-1.0f, -1));
                i++;
            } else {
                ey3VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            }
        }
    }

    public static void a(ey3 ey3Var, TLRPC.WebPage webPage, String str) {
        bf0 bf0Var = (bf0) ey3Var.r;
        ((ImageView) ey3Var.c).setImageResource(2131232212);
        ((ImageView) ey3Var.c).setVisibility(0);
        ((FrameLayout) ey3Var.h).setVisibility(8);
        ((ImageView) ey3Var.s).setVisibility(0);
        String str2 = webPage.site_name;
        if (str2 == null) {
            str2 = webPage.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((gta) ey3Var.d).l(str2, false);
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
        ((gta) ey3Var.e).l(str3, false);
        TLRPC.Photo photo = webPage.photo;
        if (photo != null) {
            TLRPC.PhotoSize x = ze4.x(photo.sizes, 320, false, null, false);
            TLRPC.PhotoSize x2 = ze4.x(webPage.photo.sizes, pl.M(40.0f), false, null, false);
            if (x != null) {
                bf0Var.setRoundRadius(pl.M(4.0f));
                bf0Var.h(1, 0L, lr5.f(x, webPage.photo), lr5.f(x2, webPage.photo), webPage, "50_50", "50_50_b", null);
                bf0Var.setVisibility(0);
            } else {
                bf0Var.setVisibility(8);
            }
        } else {
            bf0Var.setVisibility(8);
        }
        ((LinearLayout) ey3Var.b).setClickable(false);
    }

    public static void b(bf0 bf0Var, ws6 ws6Var) {
        if (ws6Var == null) {
            bf0Var.setVisibility(8);
            return;
        }
        int i = ws6Var.C;
        bf0Var.setVisibility(0);
        bf0Var.r();
        String str = ws6Var.c;
        if (str != null) {
            bf0Var.p(str, null, null);
        } else if (ws6Var.I != null) {
            if (ws6Var.b) {
                StringBuilder l = io9.l(i, "vthumb://", ":");
                l.append(ws6Var.I);
                bf0Var.p(l.toString(), null, null);
                return;
            }
            bf0Var.s(ws6Var.J, ws6Var.K, true);
            bf0Var.p("thumb://" + i + ":" + ws6Var.I, null, null);
        } else {
            bf0Var.setImageDrawable(null);
        }
    }

    public final String c(ey3 ey3Var) {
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
                sb.append(ag6.M0(2131745573, null));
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
        String a0 = ag6.a0(null, null, 2131745111, sb.toString());
        gta gtaVar = (gta) ey3Var.e;
        if (gtaVar.getMeasuredWidth() <= 0) {
            measuredWidth = pl.q.x - pl.M(140.0f);
        } else {
            measuredWidth = gtaVar.getMeasuredWidth();
        }
        float f = measuredWidth;
        if (arrayList.size() <= 2 && gtaVar.getPaint().measureText(a0) <= f) {
            return a0;
        }
        return ag6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
        if (i == rt7.y0 && this.x != null && i2 == this.c) {
            lm6 lm6Var = (lm6) objArr[0];
            for (int i3 = 0; i3 < lm6Var.m(); i3++) {
                TLRPC.WebPage webPage = (TLRPC.WebPage) lm6Var.n(i3);
                if (webPage != null && webPage.id == this.x.id) {
                    if (webPage instanceof TLRPC.TL_webPageEmpty) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            mla mlaVar = this.I;
                            if (mlaVar != null) {
                                ((wi3) mlaVar).h(0);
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
        throw new UnsupportedOperationException("Method not decompiled: defpackage.nla.e(java.lang.CharSequence, boolean):void");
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
        this.d = nic.h(k5.a(i).a).e();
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
        int i3 = rt7.y0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                rt7.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            rt7.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            rt7.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        boolean z;
        mla mlaVar;
        ws6 ws6Var;
        ws6 ws6Var2;
        int i2;
        h(i);
        this.d = nic.h(k5.a(i).a).e();
        this.e = arrayList;
        this.h = false;
        ws6 ws6Var3 = null;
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
        ey3[] ey3VarArr = this.a;
        ey3 ey3Var = ey3VarArr[0];
        gta gtaVar = (gta) ey3Var.e;
        bf0[] bf0VarArr = (bf0[]) ey3Var.n;
        gta gtaVar2 = (gta) ey3Var.d;
        ((ImageView) ey3Var.c).setImageResource(2131231117);
        ((ImageView) ey3Var.c).setVisibility(0);
        ((bf0) ey3Var.r).setVisibility(8);
        ((FrameLayout) ey3Var.h).setVisibility(0);
        ((ImageView) ey3Var.s).setVisibility(8);
        ((LinearLayout) ey3Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList2.get(i5);
                i5++;
                if (((ws6) obj).b) {
                    i3++;
                } else {
                    i4++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                if (((ws6) arrayList2.get(0)).b) {
                    i2 = 2131745105;
                } else {
                    i2 = 2131745116;
                }
                gtaVar2.l(ag6.M0(i2, null), false);
            } else if (i3 == 0) {
                gtaVar2.l(ag6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i4 == 0) {
                gtaVar2.l(ag6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                gtaVar2.l(ag6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            gtaVar.l(c(ey3Var), false);
            bf0 bf0Var = bf0VarArr[0];
            if (arrayList2.size() > 0) {
                ws6Var = (ws6) arrayList2.get(0);
            } else {
                ws6Var = null;
            }
            b(bf0Var, ws6Var);
            bf0 bf0Var2 = bf0VarArr[1];
            if (arrayList2.size() > 1) {
                ws6Var2 = (ws6) arrayList2.get(1);
            } else {
                ws6Var2 = null;
            }
            b(bf0Var2, ws6Var2);
            bf0 bf0Var3 = bf0VarArr[2];
            if (arrayList2.size() > 2) {
                ws6Var3 = (ws6) arrayList2.get(2);
            }
            b(bf0Var3, ws6Var3);
        } else {
            gtaVar2.l("", false);
            gtaVar.l("", false);
            for (bf0 bf0Var4 : bf0VarArr) {
                bf0Var4.setVisibility(8);
            }
        }
        ey3 ey3Var2 = ey3VarArr[0];
        String str = this.G;
        if (str != null) {
            ((gta) ey3Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b != b2 && (mlaVar = this.I) != null) {
            ((wi3) mlaVar).h(b2);
        }
    }

    public final void j() {
        ey3[] ey3VarArr;
        ax9 ax9Var = this.H;
        if (ax9Var != null) {
            pl.r(ax9Var);
            this.H = null;
        }
        this.F = false;
        for (ey3 ey3Var : this.a) {
            gta gtaVar = (gta) ey3Var.e;
            gtaVar.setAlpha(1.0f);
            gtaVar.setScaleX(1.0f);
            gtaVar.setScaleY(1.0f);
            ((gta) ey3Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        ey3[] ey3VarArr = this.a;
        ey3 ey3Var = ey3VarArr[0];
        ey3 ey3Var2 = ey3VarArr[1];
        ey3VarArr[0] = ey3Var2;
        ey3VarArr[1] = ey3Var;
        ey3Var2.getClass();
        ey3VarArr[0].setVisibility(0);
        ey3VarArr[0].setScaleX(0.8f);
        ey3VarArr[0].setScaleY(0.8f);
        ey3VarArr[0].setAlpha(0.0f);
        ey3VarArr[0].setTranslationY(pl.M(20.0f));
        ViewPropertyAnimator translationY = ey3VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        j63 j63Var = j63.h;
        xq8.t(translationY, j63Var, 320L);
        ey3 ey3Var3 = ey3VarArr[1];
        ey3Var3.getClass();
        ey3Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-pl.M(20.0f)).setInterpolator(j63Var).setDuration(320L).withEndAction(new ax9(ey3Var3, (byte) 28)).start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        rt7.f(this.c).b(this, rt7.y0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        rt7.f(this.c).n(this, rt7.y0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (ey3 ey3Var : this.a) {
            ((LinearLayout) ey3Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(mla mlaVar) {
        this.I = mlaVar;
    }
}
