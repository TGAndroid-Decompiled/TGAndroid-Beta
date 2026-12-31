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
public final class jia extends FrameLayout implements ss7 {
    public static final int M = 0;
    public int H;
    public boolean I;
    public String J;
    public d5a K;
    public iia L;
    public final gy3[] a;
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
    public tcd x;
    public int y;

    public jia(Activity activity, wue wueVar) {
        super(activity);
        this.a = new gy3[2];
        this.b = (byte) 0;
        this.f = new ArrayList();
        this.n = true;
        this.s = new ArrayList();
        this.w = new HashMap();
        int i = 0;
        while (true) {
            gy3[] gy3VarArr = this.a;
            if (i < gy3VarArr.length) {
                gy3VarArr[i] = new gy3(this, activity, wueVar);
                addView(this.a[i], g2i.c(-1.0f, -1));
                i++;
            } else {
                gy3VarArr[0].setVisibility(0);
                this.a[1].setVisibility(8);
                return;
            }
        }
    }

    public static void a(gy3 gy3Var, tcd tcdVar, String str) {
        wf0 wf0Var = (wf0) gy3Var.r;
        ((ImageView) gy3Var.c).setImageResource(2131232219);
        ((ImageView) gy3Var.c).setVisibility(0);
        ((FrameLayout) gy3Var.h).setVisibility(8);
        ((ImageView) gy3Var.s).setVisibility(0);
        String str2 = tcdVar.site_name;
        if (str2 == null) {
            str2 = tcdVar.title;
        }
        if (str2 == null) {
            str2 = str;
        }
        ((kpa) gy3Var.d).l(str2, false);
        String str3 = tcdVar.title;
        if (str3 == null || tcdVar.site_name == null) {
            str3 = tcdVar.description;
        }
        if (str3 == null) {
            String str4 = tcdVar.display_url;
            if (str4 != null) {
                str = str4;
            }
            str3 = str;
        }
        ((kpa) gy3Var.e).l(str3, false);
        TLRPC.Photo photo = tcdVar.photo;
        if (photo != null) {
            TLRPC.PhotoSize y = le4.y(photo.sizes, 320, false, null, false);
            TLRPC.PhotoSize y2 = le4.y(tcdVar.photo.sizes, pm.M(40.0f), false, null, false);
            if (y != null) {
                wf0Var.setRoundRadius(pm.M(4.0f));
                wf0Var.h(1, 0L, tq5.f(y, tcdVar.photo), tq5.f(y2, tcdVar.photo), tcdVar, "50_50", "50_50_b", null);
                wf0Var.setVisibility(0);
            } else {
                wf0Var.setVisibility(8);
            }
        } else {
            wf0Var.setVisibility(8);
        }
        ((LinearLayout) gy3Var.b).setClickable(false);
    }

    public static void b(wf0 wf0Var, ds6 ds6Var) {
        if (ds6Var == null) {
            wf0Var.setVisibility(8);
            return;
        }
        int i = ds6Var.C;
        wf0Var.setVisibility(0);
        wf0Var.r();
        String str = ds6Var.c;
        if (str != null) {
            wf0Var.p(str, null, null);
        } else if (ds6Var.I != null) {
            if (ds6Var.b) {
                StringBuilder n = loa.n(i, "vthumb://", ":");
                n.append(ds6Var.I);
                wf0Var.p(n.toString(), null, null);
                return;
            }
            wf0Var.s(ds6Var.J, ds6Var.K, true);
            wf0Var.p("thumb://" + i + ":" + ds6Var.I, null, null);
        } else {
            wf0Var.setImageDrawable(null);
        }
    }

    public final String c(gy3 gy3Var) {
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
                sb.append(rf6.M0(2131745430, null));
            } else {
                int size2 = arrayList.size();
                int i2 = this.c;
                if (size2 == 1) {
                    r = nth.k(i2, longValue);
                } else {
                    r = nth.r(i2, longValue);
                }
                sb.append(r);
            }
        }
        String a0 = rf6.a0(null, null, 2131744962, sb.toString());
        kpa kpaVar = (kpa) gy3Var.e;
        if (kpaVar.getMeasuredWidth() <= 0) {
            measuredWidth = pm.q.x - pm.M(140.0f);
        } else {
            measuredWidth = kpaVar.getMeasuredWidth();
        }
        float f = measuredWidth;
        if (arrayList.size() <= 2 && kpaVar.getPaint().measureText(a0) <= f) {
            return a0;
        }
        return rf6.G(arrayList.size(), "ShareSendToMany", new Object[0]);
    }

    public final void d() {
        if (this.y != 0) {
            ConnectionsManager.getInstance(l5.a(this.c).a).cancelRequest(this.y, true);
            this.y = 0;
        }
        this.H++;
    }

    @Override
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        String str;
        if (i == ws7.y0 && this.x != null && i2 == this.c) {
            bm6 bm6Var = (bm6) objArr[0];
            for (int i3 = 0; i3 < bm6Var.m(); i3++) {
                tcd tcdVar = (tcd) bm6Var.n(i3);
                if (tcdVar != null && tcdVar.id == this.x.id) {
                    if (tcdVar instanceof fdd) {
                        this.x = null;
                        d();
                        if (this.b != 0) {
                            this.b = (byte) 0;
                            iia iiaVar = this.L;
                            if (iiaVar != null) {
                                ((ri3) iiaVar).g(0);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (tcdVar instanceof edd) {
                        this.x = tcdVar;
                        ArrayList arrayList = this.s;
                        if (arrayList.isEmpty()) {
                            str = "";
                        } else {
                            str = TextUtils.join(" ", arrayList).toString();
                        }
                        HashMap hashMap = this.w;
                        if (!hashMap.containsKey(str)) {
                            hashMap.put(str, tcdVar);
                        }
                        a(this.a[0], tcdVar, str);
                        return;
                    } else {
                        return;
                    }
                }
            }
        }
    }

    public final void e(java.lang.CharSequence r8, boolean r9) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.jia.e(java.lang.CharSequence, boolean):void");
    }

    public final wf0 f(int i) {
        wf0[] wf0VarArr;
        if (this.b == 1 && (wf0VarArr = (wf0[]) this.a[0].n) != null && i >= 0 && i < wf0VarArr.length && wf0VarArr[i].getVisibility() == 0) {
            return wf0VarArr[i];
        }
        return null;
    }

    public final void g(int i) {
        h(i);
        this.d = zhf.h(l5.a(i).a).e();
        this.e = null;
        this.h = true;
        this.n = true;
        this.r = null;
        this.x = null;
        d();
        this.s.clear();
    }

    public tcd getLoadedWebPage() {
        return this.x;
    }

    public int getMode() {
        return this.b;
    }

    public final void h(int i) {
        int i2 = this.c;
        int i3 = ws7.y0;
        if (i2 == i) {
            this.c = i;
            if (isAttachedToWindow()) {
                ws7.f(this.c).b(this, i3);
                return;
            }
            return;
        }
        if (isAttachedToWindow()) {
            ws7.f(this.c).n(this, i3);
        }
        this.c = i;
        if (isAttachedToWindow()) {
            ws7.f(this.c).b(this, i3);
        }
    }

    public final void i(int i, ArrayList arrayList) {
        boolean z;
        iia iiaVar;
        ds6 ds6Var;
        ds6 ds6Var2;
        int i2;
        h(i);
        this.d = zhf.h(l5.a(i).a).e();
        this.e = arrayList;
        this.h = false;
        ds6 ds6Var3 = null;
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
        gy3[] gy3VarArr = this.a;
        gy3 gy3Var = gy3VarArr[0];
        kpa kpaVar = (kpa) gy3Var.e;
        wf0[] wf0VarArr = (wf0[]) gy3Var.n;
        kpa kpaVar2 = (kpa) gy3Var.d;
        ((ImageView) gy3Var.c).setImageResource(2131231118);
        ((ImageView) gy3Var.c).setVisibility(0);
        ((wf0) gy3Var.r).setVisibility(8);
        ((FrameLayout) gy3Var.h).setVisibility(0);
        ((ImageView) gy3Var.s).setVisibility(8);
        ((LinearLayout) gy3Var.b).setClickable(true);
        ArrayList arrayList2 = this.e;
        if (arrayList2 != null && !arrayList2.isEmpty()) {
            int size = arrayList2.size();
            int i3 = 0;
            int i4 = 0;
            int i5 = 0;
            while (i5 < size) {
                Object obj = arrayList2.get(i5);
                i5++;
                if (((ds6) obj).b) {
                    i3++;
                } else {
                    i4++;
                }
            }
            int size2 = arrayList2.size();
            if (size2 == 1) {
                if (((ds6) arrayList2.get(0)).b) {
                    i2 = 2131744956;
                } else {
                    i2 = 2131744967;
                }
                kpaVar2.l(rf6.M0(i2, null), false);
            } else if (i3 == 0) {
                kpaVar2.l(rf6.G(size2, "ShareSendPhotos", new Object[0]), false);
            } else if (i4 == 0) {
                kpaVar2.l(rf6.G(size2, "ShareSendVideos", new Object[0]), false);
            } else {
                kpaVar2.l(rf6.G(size2, "ShareSendItems", new Object[0]), false);
            }
            kpaVar.l(c(gy3Var), false);
            wf0 wf0Var = wf0VarArr[0];
            if (arrayList2.size() > 0) {
                ds6Var = (ds6) arrayList2.get(0);
            } else {
                ds6Var = null;
            }
            b(wf0Var, ds6Var);
            wf0 wf0Var2 = wf0VarArr[1];
            if (arrayList2.size() > 1) {
                ds6Var2 = (ds6) arrayList2.get(1);
            } else {
                ds6Var2 = null;
            }
            b(wf0Var2, ds6Var2);
            wf0 wf0Var3 = wf0VarArr[2];
            if (arrayList2.size() > 2) {
                ds6Var3 = (ds6) arrayList2.get(2);
            }
            b(wf0Var3, ds6Var3);
        } else {
            kpaVar2.l("", false);
            kpaVar.l("", false);
            for (wf0 wf0Var4 : wf0VarArr) {
                wf0Var4.setVisibility(8);
            }
        }
        gy3 gy3Var2 = gy3VarArr[0];
        String str = this.J;
        if (str != null) {
            ((kpa) gy3Var2.f).l(str, false);
        }
        byte b2 = this.b;
        if (b != b2 && (iiaVar = this.L) != null) {
            ((ri3) iiaVar).g(b2);
        }
    }

    public final void j() {
        gy3[] gy3VarArr;
        d5a d5aVar = this.K;
        if (d5aVar != null) {
            pm.r(d5aVar);
            this.K = null;
        }
        this.I = false;
        for (gy3 gy3Var : this.a) {
            kpa kpaVar = (kpa) gy3Var.e;
            kpaVar.setAlpha(1.0f);
            kpaVar.setScaleX(1.0f);
            kpaVar.setScaleY(1.0f);
            ((kpa) gy3Var.f).setAlpha(0.0f);
        }
    }

    public final void k() {
        gy3[] gy3VarArr = this.a;
        gy3 gy3Var = gy3VarArr[0];
        gy3 gy3Var2 = gy3VarArr[1];
        gy3VarArr[0] = gy3Var2;
        gy3VarArr[1] = gy3Var;
        gy3Var2.getClass();
        gy3VarArr[0].setVisibility(0);
        gy3VarArr[0].setScaleX(0.8f);
        gy3VarArr[0].setScaleY(0.8f);
        gy3VarArr[0].setAlpha(0.0f);
        gy3VarArr[0].setTranslationY(pm.M(20.0f));
        ViewPropertyAnimator translationY = gy3VarArr[0].animate().scaleX(1.0f).scaleY(1.0f).alpha(1.0f).translationY(0.0f);
        t43 t43Var = t43.h;
        qp8.u(translationY, t43Var, 320L);
        gy3 gy3Var3 = gy3VarArr[1];
        gy3Var3.getClass();
        gy3Var3.animate().scaleX(0.8f).scaleY(0.8f).alpha(0.0f).translationY(-pm.M(20.0f)).setInterpolator(t43Var).setDuration(320L).withEndAction(new d5a(gy3Var3, (byte) 16)).start();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ws7.f(this.c).b(this, ws7.y0);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ws7.f(this.c).n(this, ws7.y0);
        d();
    }

    public void setLayoutClickListener(View.OnClickListener onClickListener) {
        for (gy3 gy3Var : this.a) {
            ((LinearLayout) gy3Var.b).setOnClickListener(onClickListener);
        }
    }

    public void setOnModeChangeListener(iia iiaVar) {
        this.L = iiaVar;
    }
}
