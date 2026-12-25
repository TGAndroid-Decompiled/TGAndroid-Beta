package defpackage;

import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.tl.TL_stars;
public final class o9 extends FrameLayout implements i55, w6c {
    public final int a;
    public final kp b;
    public final kp c;
    public final n9 d;
    public ArrayList e;
    public boolean f;

    public o9(Activity activity, int i) {
        super(activity);
        this.e = new ArrayList();
        this.a = i;
        LinearLayout m = pl4.m(activity, 1);
        kp kpVar = new kp(activity, false, false, false);
        this.b = kpVar;
        kpVar.setTextSize(cn.M(14.0f));
        kpVar.setTypeface(cn.o());
        kpVar.setTranslationY(-cn.M(1.0f));
        m.addView(kpVar, eff.o(-1, 18));
        kp kpVar2 = new kp(activity, false, false, false);
        this.c = kpVar2;
        kpVar2.setTextSize(cn.M(13.0f));
        m.addView(kpVar2, eff.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 17));
        n9 n9Var = new n9(activity, i);
        this.d = n9Var;
        n9Var.b(299L);
        addView(m, eff.d(-1, -2.0f, 16, 14.0f, 0.0f, 90.0f, 0.0f));
        addView(n9Var, eff.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        Drawable L0 = d7c.L0(false);
        b8c M = f8c.M(d7c.c6);
        setBackground(L0);
        f8c.j(this, L0, null, M, null);
        updateColors();
        setOnClickListener(new j1(this, (byte) 4));
    }

    @Override
    public final void c(ArrayList arrayList) {
        kp kpVar;
        String str;
        String a0;
        String str2;
        String a02;
        String a03;
        boolean z;
        int i;
        ArrayList arrayList2 = new ArrayList(arrayList);
        this.e = arrayList2;
        int size = arrayList2.size();
        n9 n9Var = this.d;
        if (size == 1) {
            g55 g55Var = (g55) this.e.get(0);
            g55Var.getClass();
            if (g55Var.g(ConnectionsManager.getInstance(yuc.w0).getCurrentTime())) {
                n9Var.a(g55Var.d.auction_start_date);
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = g55Var.f;
                if (tL_starGiftAuctionState != null) {
                    i = Math.max(0, tL_starGiftAuctionState.next_round_at);
                } else {
                    i = 0;
                }
                n9Var.a(i);
            }
        } else {
            n9Var.f = 0;
            n9Var.c.b();
            n9Var.a.t(uo6.M0(2131750216, null), true, true);
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        int size2 = this.e.size();
        if (size2 == 0) {
            return;
        }
        int currentTime = ConnectionsManager.getInstance(this.a).getCurrentTime();
        int i2 = 0;
        boolean z2 = false;
        boolean z3 = false;
        while (true) {
            kpVar = this.b;
            if (i2 >= size2) {
                break;
            }
            g55 g55Var2 = (g55) this.e.get(i2);
            boolean g = g55Var2.g(currentTime);
            int i3 = size2;
            long j = g55Var2.c;
            z2 |= g;
            if (j != 0) {
                spannableStringBuilder.append((CharSequence) "*");
                spannableStringBuilder.setSpan(new co(j, kpVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            }
            int d = g55Var2.d();
            if (d != 2 && d != 3) {
                z = false;
            } else {
                z = true;
            }
            z3 |= z;
            i2++;
            size2 = i3;
        }
        int i4 = size2;
        spannableStringBuilder.append(' ');
        if (z2) {
            if (i4 == 1) {
                str = null;
                a03 = uo6.M0(2131750281, null);
            } else {
                str = null;
                a03 = uo6.a0(null, null, 2131750280, Integer.valueOf(i4));
            }
            spannableStringBuilder.append((CharSequence) a03);
        } else {
            str = null;
            if (i4 == 1) {
                a0 = uo6.M0(2131750299, null);
            } else {
                a0 = uo6.a0(null, null, 2131750298, Integer.valueOf(i4));
            }
            spannableStringBuilder.append((CharSequence) a0);
        }
        kpVar.c(spannableStringBuilder, true, true);
        this.f = false;
        kp kpVar2 = this.c;
        if (z2) {
            kpVar2.setText(uo6.M0(2131750293, str));
        } else if (z3) {
            kpVar2.setText(uo6.M0(2131750292, str));
            this.f = true;
        } else if (i4 > 1) {
            kpVar2.setText(uo6.M0(2131750288, str));
        } else {
            int i5 = ((g55) this.e.get(0)).i;
            if (i5 == 1) {
                a02 = uo6.M0(2131750291, str);
            } else if (i5 == 2) {
                a02 = uo6.M0(2131750290, str);
            } else if (i5 == 3) {
                a02 = uo6.M0(2131750289, str);
            } else {
                int i6 = i5 % 100;
                if (i6 >= 11 && i6 <= 13) {
                    str2 = null;
                    a02 = uo6.a0(null, null, 2131750282, Integer.valueOf(i5));
                } else {
                    int i7 = i5 % 10;
                    if (i7 != 1) {
                        if (i7 != 2) {
                            if (i7 != 3) {
                                str2 = null;
                                a02 = uo6.a0(null, null, 2131750282, Integer.valueOf(i5));
                            } else {
                                str2 = null;
                                a02 = uo6.a0(null, null, 2131750284, Integer.valueOf(i5));
                            }
                        } else {
                            str2 = null;
                            a02 = uo6.a0(null, null, 2131750286, Integer.valueOf(i5));
                        }
                    } else {
                        str2 = null;
                        a02 = uo6.a0(null, null, 2131750283, Integer.valueOf(i5));
                    }
                }
                kpVar2.setText(uo6.a0(str2, str2, 2131750287, a02));
            }
            str2 = str;
            kpVar2.setText(uo6.a0(str2, str2, 2131750287, a02));
        }
        updateColors();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        k55.c(i).f.add(this);
        c(k55.c(i).c);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        k55.c(this.a).f.remove(this);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(cn.M(48.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int i;
        this.b.setTextColor(d7c.v0(null, d7c.A6, false));
        if (this.f) {
            i = d7c.k7;
        } else {
            i = d7c.s6;
        }
        this.c.setTextColor(d7c.v0(null, i, false));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
