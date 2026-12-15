package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class mc6 extends e {
    public mvb E;
    public vl5 F;
    public hc6 G;
    public mvb H;
    public FrameLayout I;
    public uwb J;
    public j7a K;
    public hc6 L;
    public mvb M;
    public int N;
    public boolean O;
    public final ArrayList P;
    public final int[] Q;
    public final ArrayList R;
    public final int[] S;
    public lc6 T;
    public de U;
    public boolean V;
    public int W;
    public final boolean a;
    public final long b;
    public pwa c;
    public pwa d;
    public TLRPC.TL_chatInviteExported e;
    public jc6 f;
    public mvb h;
    public avb n;
    public kc6 r;
    public TextView s;
    public mvb w;
    public TextView x;
    public vl5 y;

    public mc6(int i, long j) {
        super(null);
        this.N = -3;
        this.P = new ArrayList();
        this.Q = new int[]{3600, 86400, 604800};
        this.R = new ArrayList();
        this.S = new int[]{1, 10, 100};
        this.a = i;
        this.b = j;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(cyb.zi));
        hashSet.add(Integer.valueOf(cyb.xi));
        hashSet.add(Integer.valueOf(cyb.n8));
        hashSet.add(Integer.valueOf(cyb.u8));
        hashSet.add(Integer.valueOf(cyb.p8));
        hashSet.add(Integer.valueOf(cyb.m8));
        hashSet.add(Integer.valueOf(cyb.v6));
        hashSet.add(Integer.valueOf(cyb.F6));
    }

    public final void b0(int i) {
        int[] iArr;
        long j = i;
        this.x.setText(hi6.s(j, false));
        int currentTime = i - getConnectionsManager().getCurrentTime();
        ArrayList arrayList = this.P;
        arrayList.clear();
        int i2 = 0;
        boolean z = false;
        int i3 = 0;
        while (true) {
            iArr = this.Q;
            if (i2 >= iArr.length) {
                break;
            }
            if (!z && currentTime < iArr[i2]) {
                arrayList.add(Integer.valueOf(currentTime));
                i3 = i2;
                z = true;
            }
            i2 = io4.g(iArr[i2], i2, 1, arrayList);
        }
        if (!z) {
            arrayList.add(Integer.valueOf(currentTime));
            i3 = iArr.length;
        }
        int size = arrayList.size();
        int i4 = size + 1;
        String[] strArr = new String[i4];
        for (int i5 = 0; i5 < i4; i5++) {
            if (i5 == size) {
                strArr[i5] = hi6.M0(2131747848, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = hi6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = hi6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = hi6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = hi6.M0(2131748249, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = hi6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = hi6.D0().B0().format(1000 * j);
                }
            }
        }
        this.d.b(i3, null, strArr);
    }

    public final void c0(int i) {
        int[] iArr;
        int i2;
        ArrayList arrayList = this.R;
        arrayList.clear();
        int i3 = 0;
        boolean z = false;
        int i4 = 0;
        while (true) {
            iArr = this.S;
            if (i3 >= iArr.length) {
                break;
            }
            if (!z && i <= (i2 = iArr[i3])) {
                if (i != i2) {
                    arrayList.add(Integer.valueOf(i));
                }
                i4 = i3;
                z = true;
            }
            i3 = io4.g(iArr[i3], i3, 1, arrayList);
        }
        if (!z) {
            arrayList.add(Integer.valueOf(i));
            i4 = iArr.length;
        }
        int size = arrayList.size();
        int i5 = size + 1;
        String[] strArr = new String[i5];
        for (int i6 = 0; i6 < i5; i6++) {
            if (i6 == size) {
                strArr[i6] = hi6.M0(2131747848, null);
            } else {
                strArr[i6] = ((Integer) arrayList.get(i6)).toString();
            }
        }
        this.c.b(i4, null, strArr);
    }

    @Override
    public final android.view.View createView(android.content.Context r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.mc6.createView(android.content.Context):android.view.View");
    }

    public final void d0() {
        ArrayList arrayList = this.R;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.S;
            if (i < iArr.length) {
                i = io4.g(iArr[i], i, 1, arrayList);
            } else {
                this.c.b(3, null, "1", "10", "100", hi6.M0(2131747848, null));
                return;
            }
        }
    }

    public final void e0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        int i;
        this.e = tL_chatInviteExported;
        if (this.fragmentView != null && tL_chatInviteExported != null) {
            int i2 = tL_chatInviteExported.expire_date;
            if (i2 > 0) {
                b0(i2);
                this.W = ((Integer) this.P.get(this.d.getSelectedIndex())).intValue();
            } else {
                this.W = 0;
            }
            int i3 = tL_chatInviteExported.usage_limit;
            if (i3 > 0) {
                c0(i3);
                this.G.setText(Integer.toString(tL_chatInviteExported.usage_limit));
            }
            jc6 jc6Var = this.f;
            if (jc6Var != null) {
                ezb.h(cyb.X5, null, jc6Var);
                this.f.setChecked(tL_chatInviteExported.request_needed);
            }
            boolean z = true;
            f0(!tL_chatInviteExported.request_needed);
            if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
                qy3.l(spannableStringBuilder, this.L.getPaint().getFontMetricsInt(), false);
                this.L.setText(spannableStringBuilder);
            }
            avb avbVar = this.n;
            if (avbVar != null) {
                if (tL_chatInviteExported.subscription_pricing == null) {
                    z = false;
                }
                avbVar.setChecked(z);
            }
            if (tL_chatInviteExported.subscription_pricing != null) {
                jc6 jc6Var2 = this.f;
                if (jc6Var2 != null) {
                    jc6Var2.setChecked(false);
                    this.f.setCheckBoxIcon(2131232539);
                }
                mvb mvbVar = this.h;
                if (mvbVar != null) {
                    mvbVar.setText(hi6.M0(2131754186, null));
                }
            }
            kc6 kc6Var = this.r;
            if (kc6Var != null) {
                if (tL_chatInviteExported.subscription_pricing != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                kc6Var.setVisibility(i);
                this.r.setText(Long.toString(tL_chatInviteExported.subscription_pricing.amount));
                this.r.d.setClickable(false);
                this.r.d.setFocusable(false);
                this.r.d.setFocusableInTouchMode(false);
                this.r.d.setLongClickable(false);
            }
        }
    }

    public final void f0(boolean z) {
        int i;
        int i2;
        int i3;
        vl5 vl5Var = this.F;
        int i4 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        vl5Var.setVisibility(i);
        pwa pwaVar = this.c;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        pwaVar.setVisibility(i2);
        hc6 hc6Var = this.G;
        if (z) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        hc6Var.setVisibility(i3);
        mvb mvbVar = this.H;
        if (z) {
            i4 = 0;
        }
        mvbVar.setVisibility(i4);
    }

    @Override
    public final void finishFragment() {
        this.K.getLayoutParams().height = this.K.getHeight();
        super.finishFragment();
    }

    @Override
    public final j7a getScrollViewForSimpleGlass() {
        return this.K;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
