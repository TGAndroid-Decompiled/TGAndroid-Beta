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
public final class ana extends FrameLayout implements uv7 {
    public static final int M = 0;
    public int H;
    public boolean I;
    public String J;
    public i7a K;
    public zma L;
    public final wz3[] a;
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
    public j2d x;
    public int y;

    public ana(Activity activity, wie wieVar) {
        super(activity);
        this.a = new wz3[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            wz3[] wz3VarArr = this.a;
            if (i < wz3VarArr.length) {
                wz3VarArr[i] = new wz3(this, activity, wieVar);
                addView(this.a[i], nqh.c(-1.0f, -1));
                i++;
            } else {
                wz3VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            }
        }
    }

    public static void a(wz3 wz3Var, j2d j2dVar, String str) {
        cg0 cg0Var = (cg0) wz3Var.r;
        ((ImageView) wz3Var.c).setImageResource(2131232219);
        ((ImageView) wz3Var.c).setVisibility(0);
        ((FrameLayout) wz3Var.h).setVisibility(8);
        ((ImageView) wz3Var.s).setVisibility(0);
        String str2 = j2dVar.site_name;
        if (str2 == null) {
            str2 = j2dVar.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((hua) wz3Var.d).l(str2, false);
        String str3 = j2dVar.title;
        if (str3 == null || j2dVar.site_name == null) {
            str3 = j2dVar.description;
        }
        if (str3 == null) {
            String str4 = j2dVar.display_url;
            if (str4 != null) {
                str = str4;
            }
            str3 = str;
        }
        ((hua) wz3Var.e).l(str3, false);
        TLRPC.Photo photo = j2dVar.photo;
        if (photo != null) {
            TLRPC.PhotoSize y = og4.y(photo.sizes, 320, false, null, false);
            TLRPC.PhotoSize y2 = og4.y(j2dVar.photo.sizes, nm.M(40.0f), false, null, false);
            if (y != null) {
                cg0Var.setRoundRadius(nm.M(4.0f));
                cg0Var.h(1, 0L, yt5.f(y, j2dVar.photo), yt5.f(y2, j2dVar.photo), j2dVar, "50_50", "50_50_b", null);
                cg0Var.setVisibility(0);
            } else {
                cg0Var.setVisibility(8);
            }
        } else {
            cg0Var.setVisibility(8);
        }
        ((LinearLayout) wz3Var.b).setClickable(false);
    }

    public static void b(cg0 cg0Var, uu6 uu6Var) {
        if (uu6Var == null) {
            cg0Var.setVisibility(8);
            return;
        }
        int i = uu6Var.C;
        cg0Var.setVisibility(0);
        cg0Var.r();
        String str = uu6Var.c;
        if (str != null) {
            cg0Var.p(str, null, null);
        } else if (uu6Var.I != null) {
            if (uu6Var.b) {
                StringBuilder m = emb.m(i, "vthumb://", ":");
                m.append(uu6Var.I);
                cg0Var.p(m.toString(), null, null);
                return;
            }
            cg0Var.s(uu6Var.J, uu6Var.K, true);
            cg0Var.p("thumb://" + i + ":" + uu6Var.I, null, null);
        } else {
            cg0Var.setImageDrawable(null);
        }
    }

    public final String c(wz3 wz3Var) {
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
                sb.append(ki6.M0(2131745463, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                if (size2 == 1) {
                    r = fj3.k(i2, longValue);
                } else {
                    r = fj3.r(i2, longValue);
                }
                sb.append(r);
            }
        }
        String a0 = ki6.a0(null, null, 2131744995, sb.toString());
        hua huaVar = (hua) wz3Var.e;
        if (huaVar.getMeasuredWidth() <= 0) {
            measuredWidth = nm.q.x - nm.M(140.0f);
        } else {
            measuredWidth = huaVar.getMeasuredWidth();
        }
        float f = measuredWidth;
        if (arrayList.size() <= 2 && huaVar.getPaint().measureText(a0) <= f) {
            return a0;
        }
        return ki6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
    }

    public final void d() {
        if (this.y != 0) {
            ConnectionsManager.getInstance(j5.a(this.c).a).cancelRequest(this.y, true);
            this.y = 0;
        }
        this.H++;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i == yv7.y0 && this.x != null && i2 == this.c) {
            xo6 xo6Var = (xo6) objArr[0];
            for (int i3 = 0; i3 < xo6Var.m(); i3++) {
                j2d j2dVar = (j2d) xo6Var.n(i3);
                if (j2dVar != null && j2dVar.id == this.x.id) {
                    if (j2dVar instanceof l2d) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            zma zmaVar = this.L;
                            if (zmaVar != null) {
                                ((hk3) zmaVar).g(0);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (j2dVar instanceof k2d) {
                        this.x = j2dVar;
                        ArrayList arrayList = this.s;
                        if (arrayList.isEmpty()) {
                            str = "";
                        } else {
                            str = TextUtils.join(" ", arrayList).toString();
                        }
                        HashMap hashMap = this.w;
                        if (!hashMap.containsKey(str)) {
                            hashMap.put(str, j2dVar);
                        }
                        a(this.a[0], j2dVar, str);
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final void e(java.lang.CharSequence r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ana.e(java.lang.CharSequence, boolean):void");
    }

    public final cg0 f(int i) {
        cg0[] cg0VarArr;
        if (this.b == 1 && (cg0VarArr = (cg0[]) this.a[0].n) != null && i >= 0 && i < cg0VarArr.length && cg0VarArr[i].getVisibility() == 0) {
            return cg0VarArr[i];
        }
        return null;
    }

    public final void g(int i) {
        h(i);
        this.d = b6f.h(j5.a(i).a).e();
        this.e = null;
        this.h = true;
        this.n = true;
        this.r = null;
        this.x = null;
        d();
        this.s.clear();
    }

    public j2d getLoadedWebPage() {
        return this.x;
    }

    public int getMode() {
        return this.b;
    }

    public final void h(int i) {
        int i2 = this.c;
        int i3 = yv7.y0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                yv7.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            yv7.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            yv7.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        boolean z;
        zma zmaVar;
        uu6 uu6Var;
        uu6 uu6Var2;
        int i2;
        h(i);
        this.d = b6f.h(j5.a(i).a).e();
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
        wz3[] wz3VarArr = this.a;
        wz3 wz3Var = wz3VarArr[0];
        hua huaVar = (hua) wz3Var.e;
        cg0[] cg0VarArr = (cg0[]) wz3Var.n;
        hua huaVar2 = (hua) wz3Var.d;
        ((ImageView) wz3Var.c).setImageResource(2131231118);
        ((ImageView) wz3Var.c).setVisibility(0);
        ((cg0) wz3Var.r).setVisibility(8);
        ((FrameLayout) wz3Var.h).setVisibility(0);
        ((ImageView) wz3Var.s).setVisibility(8);
        ((LinearLayout) wz3Var.b).setClickable(true);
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
                    i2 = 2131744989;
                } else {
                    i2 = 2131745000;
                }
                huaVar2.l(ki6.M0(i2, null), false);
            } else if (i3 == 0) {
                huaVar2.l(ki6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i4 == 0) {
                huaVar2.l(ki6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                huaVar2.l(ki6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            huaVar.l(c(wz3Var), false);
            cg0 cg0Var = cg0VarArr[0];
            if (arrayList2.size() > 0) {
                uu6Var = (uu6) arrayList2.get(0);
            } else {
                uu6Var = null;
            }
            b(cg0Var, uu6Var);
            cg0 cg0Var2 = cg0VarArr[1];
            if (arrayList2.size() > 1) {
                uu6Var2 = (uu6) arrayList2.get(1);
            } else {
                uu6Var2 = null;
            }
            b(cg0Var2, uu6Var2);
            cg0 cg0Var3 = cg0VarArr[2];
            if (arrayList2.size() > 2) {
                uu6Var3 = (uu6) arrayList2.get(2);
            }
            b(cg0Var3, uu6Var3);
        } else {
            huaVar2.l("", false);
            huaVar.l("", false);
            for (cg0 cg0Var4 : cg0VarArr) {
                cg0Var4.setVisibility(8);
            }
        }
        wz3 wz3Var2 = wz3VarArr[0];
        String str = this.J;
        if (str != null) {
            ((hua) wz3Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b != b2 && (zmaVar = this.L) != null) {
            ((hk3) zmaVar).g(b2);
        }
    }

    public final void j() {
        wz3[] wz3VarArr;
        i7a i7aVar = this.K;
        if (i7aVar != null) {
            nm.r(i7aVar);
            this.K = null;
        }
        this.I = false;
        for (wz3 wz3Var : this.a) {
            hua huaVar = (hua) wz3Var.e;
            huaVar.setAlpha(1.0f);
            huaVar.setScaleX(1.0f);
            huaVar.setScaleY(1.0f);
            ((hua) wz3Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        wz3[] wz3VarArr = this.a;
        wz3 wz3Var = wz3VarArr[0];
        wz3 wz3Var2 = wz3VarArr[1];
        wz3VarArr[0] = wz3Var2;
        wz3VarArr[1] = wz3Var;
        wz3Var2.getClass();
        wz3VarArr[0].setVisibility(0);
        wz3VarArr[0].setScaleX(0.8f);
        wz3VarArr[0].setScaleY(0.8f);
        wz3VarArr[0].setAlpha(0.0f);
        wz3VarArr[0].setTranslationY(nm.M(20.0f));
        ViewPropertyAnimator translationY = wz3VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        h63 h63Var = h63.h;
        vs8.u(translationY, h63Var, 320L);
        wz3 wz3Var3 = wz3VarArr[1];
        wz3Var3.getClass();
        wz3Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-nm.M(20.0f)).setInterpolator(h63Var).setDuration(320L).withEndAction(new i7a(wz3Var3, (byte) 17)).start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        yv7.f(this.c).b(this, yv7.y0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        yv7.f(this.c).n(this, yv7.y0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (wz3 wz3Var : this.a) {
            ((LinearLayout) wz3Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(zma zmaVar) {
        this.L = zmaVar;
    }
}
