package defpackage;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
public final class aj6 extends e {
    public m4c H;
    public tr5 I;
    public vi6 J;
    public m4c K;
    public FrameLayout L;
    public u5c M;
    public tfa N;
    public vi6 O;
    public m4c P;
    public int Q;
    public boolean R;
    public final ArrayList S;
    public final int[] T;
    public final ArrayList U;
    public final int[] V;
    public zi6 W;
    public ef X;
    public boolean Y;
    public int Z;
    public final boolean a;
    public final long b;
    public m5b c;
    public m5b d;
    public TLRPC.TL_chatInviteExported e;
    public xi6 f;
    public m4c h;
    public a4c n;
    public yi6 r;
    public TextView s;
    public m4c w;
    public TextView x;
    public tr5 y;

    public aj6(int i, long j) {
        super(null);
        this.Q = -3;
        this.S = new ArrayList();
        this.T = new int[]{3600, 86400, 604800};
        this.U = new ArrayList();
        this.V = new int[]{1, 10, 100};
        this.a = i;
        this.b = j;
    }

    @Override
    public final void addThemeColorKeys(HashSet hashSet) {
        super.addThemeColorKeys(hashSet);
        hashSet.add(Integer.valueOf(d7c.zi));
        hashSet.add(Integer.valueOf(d7c.xi));
        hashSet.add(Integer.valueOf(d7c.n8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.p8));
        hashSet.add(Integer.valueOf(d7c.m8));
        hashSet.add(Integer.valueOf(d7c.v6));
        hashSet.add(Integer.valueOf(d7c.F6));
    }

    @Override
    public final android.view.View createView(android.content.Context r26) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.aj6.createView(android.content.Context):android.view.View");
    }

    @Override
    public final void finishFragment() {
        this.N.getLayoutParams().height = this.N.getHeight();
        super.finishFragment();
    }

    @Override
    public final tfa getScrollViewForSimpleGlass() {
        return this.N;
    }

    @Override
    public final ArrayList getThemeDescriptions() {
        return new ArrayList();
    }

    public final void h0(int i) {
        int[] iArr;
        long j = i;
        this.x.setText(uo6.s(j, false));
        int currentTime = i - getConnectionsManager().getCurrentTime();
        ArrayList arrayList = this.S;
        arrayList.clear();
        int i2 = 0;
        boolean z = false;
        int i3 = 0;
        while (true) {
            iArr = this.T;
            if (i2 >= iArr.length) {
                break;
            }
            if (!z && currentTime < iArr[i2]) {
                arrayList.add(Integer.valueOf(currentTime));
                i3 = i2;
                z = true;
            }
            i2 = jz6.f(iArr[i2], i2, 1, arrayList);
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
                strArr[i5] = uo6.M0(2131747771, null);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[0]) {
                strArr[i5] = uo6.G(1, "Hours", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[1]) {
                strArr[i5] = uo6.G(1, "Days", new Object[0]);
            } else if (((Integer) arrayList.get(i5)).intValue() == iArr[2]) {
                strArr[i5] = uo6.G(1, "Weeks", new Object[0]);
            } else {
                long j2 = currentTime;
                if (j2 < 86400) {
                    strArr[i5] = uo6.M0(2131748170, null);
                } else if (j2 < 31449600) {
                    strArr[i5] = uo6.D0().v0().format(1000 * j);
                } else {
                    strArr[i5] = uo6.D0().B0().format(1000 * j);
                }
            }
        }
        this.d.b(i3, null, strArr);
    }

    public final void i0(int i) {
        int[] iArr;
        int i2;
        ArrayList arrayList = this.U;
        arrayList.clear();
        int i3 = 0;
        boolean z = false;
        int i4 = 0;
        while (true) {
            iArr = this.V;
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
            i3 = jz6.f(iArr[i3], i3, 1, arrayList);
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
                strArr[i6] = uo6.M0(2131747771, null);
            } else {
                strArr[i6] = ((Integer) arrayList.get(i6)).toString();
            }
        }
        this.c.b(i4, null, strArr);
    }

    @Override
    public final boolean isSupportEdgeToEdge() {
        return true;
    }

    public final void j0() {
        ArrayList arrayList = this.U;
        arrayList.clear();
        int i = 0;
        while (true) {
            int[] iArr = this.V;
            if (i < iArr.length) {
                i = jz6.f(iArr[i], i, 1, arrayList);
            } else {
                this.c.b(3, null, "1", "10", "100", uo6.M0(2131747771, null));
                return;
            }
        }
    }

    public final void k0(TLRPC.TL_chatInviteExported tL_chatInviteExported) {
        int i;
        this.e = tL_chatInviteExported;
        if (this.fragmentView != null && tL_chatInviteExported != null) {
            int i2 = tL_chatInviteExported.expire_date;
            if (i2 > 0) {
                h0(i2);
                this.Z = ((Integer) this.S.get(this.d.getSelectedIndex())).intValue();
            } else {
                this.Z = 0;
            }
            int i3 = tL_chatInviteExported.usage_limit;
            if (i3 > 0) {
                i0(i3);
                this.J.setText(Integer.toString(tL_chatInviteExported.usage_limit));
            }
            xi6 xi6Var = this.f;
            if (xi6Var != null) {
                f8c.h(d7c.X5, null, xi6Var);
                this.f.setChecked(tL_chatInviteExported.request_needed);
            }
            boolean z = true;
            l0(!tL_chatInviteExported.request_needed);
            if (!TextUtils.isEmpty(tL_chatInviteExported.title)) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(tL_chatInviteExported.title);
                s24.l(spannableStringBuilder, this.O.getPaint().getFontMetricsInt(), false);
                this.O.setText(spannableStringBuilder);
            }
            a4c a4cVar = this.n;
            if (a4cVar != null) {
                if (tL_chatInviteExported.subscription_pricing == null) {
                    z = false;
                }
                a4cVar.setChecked(z);
            }
            if (tL_chatInviteExported.subscription_pricing != null) {
                xi6 xi6Var2 = this.f;
                if (xi6Var2 != null) {
                    xi6Var2.setChecked(false);
                    this.f.setCheckBoxIcon(2131232544);
                }
                m4c m4cVar = this.h;
                if (m4cVar != null) {
                    m4cVar.setText(uo6.M0(2131754154, null));
                }
            }
            yi6 yi6Var = this.r;
            if (yi6Var != null) {
                if (tL_chatInviteExported.subscription_pricing != null) {
                    i = 0;
                } else {
                    i = 8;
                }
                yi6Var.setVisibility(i);
                this.r.setText(Long.toString(tL_chatInviteExported.subscription_pricing.amount));
                this.r.d.setClickable(false);
                this.r.d.setFocusable(false);
                this.r.d.setFocusableInTouchMode(false);
                this.r.d.setLongClickable(false);
            }
        }
    }

    public final void l0(boolean z) {
        int i;
        int i2;
        int i3;
        tr5 tr5Var = this.I;
        int i4 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        tr5Var.setVisibility(i);
        m5b m5bVar = this.c;
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        m5bVar.setVisibility(i2);
        vi6 vi6Var = this.J;
        if (z) {
            i3 = 0;
        } else {
            i3 = 8;
        }
        vi6Var.setVisibility(i3);
        m4c m4cVar = this.K;
        if (z) {
            i4 = 0;
        }
        m4cVar.setVisibility(i4);
    }

    @Override
    public final boolean useSimpleActionBar() {
        return true;
    }
}
