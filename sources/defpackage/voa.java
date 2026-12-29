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
public final class voa extends FrameLayout implements ax7 {
    public static final int M = 0;
    public int H;
    public boolean I;
    public String J;
    public l8a K;
    public uoa L;
    public final xz3[] a;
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
    public d5d x;
    public int y;

    public voa(Activity activity, ule uleVar) {
        super(activity);
        this.a = new xz3[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            xz3[] xz3VarArr = this.a;
            if (i < xz3VarArr.length) {
                xz3VarArr[i] = new xz3(this, activity, uleVar);
                addView(this.a[i], euh.c(-1.0f, -1));
                i++;
            } else {
                xz3VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            }
        }
    }

    public static void a(xz3 xz3Var, d5d d5dVar, String str) {
        cg0 cg0Var = (cg0) xz3Var.r;
        ((ImageView) xz3Var.c).setImageResource(2131232219);
        ((ImageView) xz3Var.c).setVisibility(0);
        ((FrameLayout) xz3Var.h).setVisibility(8);
        ((ImageView) xz3Var.s).setVisibility(0);
        String str2 = d5dVar.site_name;
        if (str2 == null) {
            str2 = d5dVar.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((bwa) xz3Var.d).l(str2, false);
        String str3 = d5dVar.title;
        if (str3 == null || d5dVar.site_name == null) {
            str3 = d5dVar.description;
        }
        if (str3 == null) {
            String str4 = d5dVar.display_url;
            if (str4 != null) {
                str = str4;
            }
            str3 = str;
        }
        ((bwa) xz3Var.e).l(str3, false);
        TLRPC.Photo photo = d5dVar.photo;
        if (photo != null) {
            TLRPC.PhotoSize y = pg4.y(photo.sizes, 320, false, null, false);
            TLRPC.PhotoSize y2 = pg4.y(d5dVar.photo.sizes, nm.M(40.0f), false, null, false);
            if (y != null) {
                cg0Var.setRoundRadius(nm.M(4.0f));
                cg0Var.h(1, 0L, au5.f(y, d5dVar.photo), au5.f(y2, d5dVar.photo), d5dVar, "50_50", "50_50_b", null);
                cg0Var.setVisibility(0);
            } else {
                cg0Var.setVisibility(8);
            }
        } else {
            cg0Var.setVisibility(8);
        }
        ((LinearLayout) xz3Var.b).setClickable(false);
    }

    public static void b(cg0 cg0Var, bw6 bw6Var) {
        if (bw6Var == null) {
            cg0Var.setVisibility(8);
            return;
        }
        int i = bw6Var.C;
        cg0Var.setVisibility(0);
        cg0Var.r();
        String str = bw6Var.c;
        if (str != null) {
            cg0Var.p(str, null, null);
        } else if (bw6Var.I != null) {
            if (bw6Var.b) {
                StringBuilder m = mob.m(i, "vthumb://", ":");
                m.append(bw6Var.I);
                cg0Var.p(m.toString(), null, null);
                return;
            }
            cg0Var.s(bw6Var.J, bw6Var.K, true);
            cg0Var.p("thumb://" + i + ":" + bw6Var.I, null, null);
        } else {
            cg0Var.setImageDrawable(null);
        }
    }

    public final String c(xz3 xz3Var) {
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
                sb.append(fj6.M0(2131745430, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                if (size2 == 1) {
                    r = gj3.k(i2, longValue);
                } else {
                    r = gj3.r(i2, longValue);
                }
                sb.append(r);
            }
        }
        String a0 = fj6.a0(null, null, 2131744962, sb.toString());
        bwa bwaVar = (bwa) xz3Var.e;
        if (bwaVar.getMeasuredWidth() <= 0) {
            measuredWidth = nm.q.x - nm.M(140.0f);
        } else {
            measuredWidth = bwaVar.getMeasuredWidth();
        }
        float f = measuredWidth;
        if (arrayList.size() <= 2 && bwaVar.getPaint().measureText(a0) <= f) {
            return a0;
        }
        return fj6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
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
        if (i == ex7.y0 && this.x != null && i2 == this.c) {
            sp6 sp6Var = (sp6) objArr[0];
            for (int i3 = 0; i3 < sp6Var.m(); i3++) {
                d5d d5dVar = (d5d) sp6Var.n(i3);
                if (d5dVar != null && d5dVar.id == this.x.id) {
                    if (d5dVar instanceof f5d) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            uoa uoaVar = this.L;
                            if (uoaVar != null) {
                                ((ik3) uoaVar).g(0);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (d5dVar instanceof e5d) {
                        this.x = d5dVar;
                        ArrayList arrayList = this.s;
                        if (arrayList.isEmpty()) {
                            str = "";
                        } else {
                            str = TextUtils.join(" ", arrayList).toString();
                        }
                        HashMap hashMap = this.w;
                        if (!hashMap.containsKey(str)) {
                            hashMap.put(str, d5dVar);
                        }
                        a(this.a[0], d5dVar, str);
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final void e(java.lang.CharSequence r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.voa.e(java.lang.CharSequence, boolean):void");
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
        this.d = t9f.h(j5.a(i).a).e();
        this.e = null;
        this.h = true;
        this.n = true;
        this.r = null;
        this.x = null;
        d();
        this.s.clear();
    }

    public d5d getLoadedWebPage() {
        return this.x;
    }

    public int getMode() {
        return this.b;
    }

    public final void h(int i) {
        int i2 = this.c;
        int i3 = ex7.y0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                ex7.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            ex7.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            ex7.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        boolean z;
        uoa uoaVar;
        bw6 bw6Var;
        bw6 bw6Var2;
        int i2;
        h(i);
        this.d = t9f.h(j5.a(i).a).e();
        this.e = arrayList;
        this.h = false;
        bw6 bw6Var3 = null;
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
        xz3[] xz3VarArr = this.a;
        xz3 xz3Var = xz3VarArr[0];
        bwa bwaVar = (bwa) xz3Var.e;
        cg0[] cg0VarArr = (cg0[]) xz3Var.n;
        bwa bwaVar2 = (bwa) xz3Var.d;
        ((ImageView) xz3Var.c).setImageResource(2131231118);
        ((ImageView) xz3Var.c).setVisibility(0);
        ((cg0) xz3Var.r).setVisibility(8);
        ((FrameLayout) xz3Var.h).setVisibility(0);
        ((ImageView) xz3Var.s).setVisibility(8);
        ((LinearLayout) xz3Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList2.get(i5);
                i5++;
                if (((bw6) obj).b) {
                    i3++;
                } else {
                    i4++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                if (((bw6) arrayList2.get(0)).b) {
                    i2 = 2131744956;
                } else {
                    i2 = 2131744967;
                }
                bwaVar2.l(fj6.M0(i2, null), false);
            } else if (i3 == 0) {
                bwaVar2.l(fj6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i4 == 0) {
                bwaVar2.l(fj6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                bwaVar2.l(fj6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            bwaVar.l(c(xz3Var), false);
            cg0 cg0Var = cg0VarArr[0];
            if (arrayList2.size() > 0) {
                bw6Var = (bw6) arrayList2.get(0);
            } else {
                bw6Var = null;
            }
            b(cg0Var, bw6Var);
            cg0 cg0Var2 = cg0VarArr[1];
            if (arrayList2.size() > 1) {
                bw6Var2 = (bw6) arrayList2.get(1);
            } else {
                bw6Var2 = null;
            }
            b(cg0Var2, bw6Var2);
            cg0 cg0Var3 = cg0VarArr[2];
            if (arrayList2.size() > 2) {
                bw6Var3 = (bw6) arrayList2.get(2);
            }
            b(cg0Var3, bw6Var3);
        } else {
            bwaVar2.l("", false);
            bwaVar.l("", false);
            for (cg0 cg0Var4 : cg0VarArr) {
                cg0Var4.setVisibility(8);
            }
        }
        xz3 xz3Var2 = xz3VarArr[0];
        String str = this.J;
        if (str != null) {
            ((bwa) xz3Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b != b2 && (uoaVar = this.L) != null) {
            ((ik3) uoaVar).g(b2);
        }
    }

    public final void j() {
        xz3[] xz3VarArr;
        l8a l8aVar = this.K;
        if (l8aVar != null) {
            nm.r(l8aVar);
            this.K = null;
        }
        this.I = false;
        for (xz3 xz3Var : this.a) {
            bwa bwaVar = (bwa) xz3Var.e;
            bwaVar.setAlpha(1.0f);
            bwaVar.setScaleX(1.0f);
            bwaVar.setScaleY(1.0f);
            ((bwa) xz3Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        xz3[] xz3VarArr = this.a;
        xz3 xz3Var = xz3VarArr[0];
        xz3 xz3Var2 = xz3VarArr[1];
        xz3VarArr[0] = xz3Var2;
        xz3VarArr[1] = xz3Var;
        xz3Var2.getClass();
        xz3VarArr[0].setVisibility(0);
        xz3VarArr[0].setScaleX(0.8f);
        xz3VarArr[0].setScaleY(0.8f);
        xz3VarArr[0].setAlpha(0.0f);
        xz3VarArr[0].setTranslationY(nm.M(20.0f));
        ViewPropertyAnimator translationY = xz3VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        i63 i63Var = i63.h;
        nu8.u(translationY, i63Var, 320L);
        xz3 xz3Var3 = xz3VarArr[1];
        xz3Var3.getClass();
        xz3Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-nm.M(20.0f)).setInterpolator(i63Var).setDuration(320L).withEndAction(new l8a(xz3Var3, (byte) 19)).start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ex7.f(this.c).b(this, ex7.y0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ex7.f(this.c).n(this, ex7.y0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (xz3 xz3Var : this.a) {
            ((LinearLayout) xz3Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(uoa uoaVar) {
        this.L = uoaVar;
    }
}
