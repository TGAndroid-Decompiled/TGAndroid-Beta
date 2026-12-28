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
public final class m9 extends FrameLayout implements e15, tie {
    public final int a;
    public final vo b;
    public final vo c;
    public final l9 d;
    public ArrayList e;
    public boolean f;

    public m9(Activity activity, int i) {
        super(activity);
        this.e = new ArrayList();
        this.a = i;
        LinearLayout m = rh4.m(activity, 1);
        vo voVar = new vo(activity, false, false, false);
        this.b = voVar;
        voVar.setTextSize(nm.M(14.0f));
        voVar.setTypeface(nm.o());
        voVar.setTranslationY(-nm.M(1.0f));
        m.addView(voVar, nqh.o(-1, 18));
        vo voVar2 = new vo(activity, false, false, false);
        this.c = voVar2;
        voVar2.setTextSize(nm.M(13.0f));
        m.addView(voVar2, nqh.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 17));
        l9 l9Var = new l9(activity, i);
        this.d = l9Var;
        l9Var.b(299L);
        addView(m, nqh.d(-1, -2.0f, 16, 14.0f, 0.0f, 90.0f, 0.0f));
        addView(l9Var, nqh.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        Drawable L0 = aje.L0(false);
        yje M = cke.M(aje.c6);
        setBackground(L0);
        cke.j(this, L0, null, M, null);
        updateColors();
        setOnClickListener(new j1(this, (byte) 4));
    }

    @Override
    public final void c(ArrayList arrayList) {
        vo voVar;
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
        l9 l9Var = this.d;
        if (size == 1) {
            c15 c15Var = (c15) this.e.get(0);
            c15Var.getClass();
            if (c15Var.g(ConnectionsManager.getInstance(b6f.w0).getCurrentTime())) {
                l9Var.a(c15Var.d.auction_start_date);
            } else {
                dqc dqcVar = c15Var.f;
                if (dqcVar != null) {
                    i = Math.max(0, dqcVar.next_round_at);
                } else {
                    i = 0;
                }
                l9Var.a(i);
            }
        } else {
            l9Var.f = 0;
            l9Var.c.b();
            l9Var.a.t(ki6.M0(2131750216, null), true, true);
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
            voVar = this.b;
            if (i2 >= size2) {
                break;
            }
            c15 c15Var2 = (c15) this.e.get(i2);
            boolean g = c15Var2.g(currentTime);
            int i3 = size2;
            long j = c15Var2.c;
            z2 |= g;
            if (j != 0) {
                spannableStringBuilder.append((CharSequence) "*");
                spannableStringBuilder.setSpan(new nn(j, voVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            }
            int d = c15Var2.d();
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
                a03 = ki6.M0(2131750281, null);
            } else {
                str = null;
                a03 = ki6.a0(null, null, 2131750280, Integer.valueOf(i4));
            }
            spannableStringBuilder.append((CharSequence) a03);
        } else {
            str = null;
            if (i4 == 1) {
                a0 = ki6.M0(2131750299, null);
            } else {
                a0 = ki6.a0(null, null, 2131750298, Integer.valueOf(i4));
            }
            spannableStringBuilder.append((CharSequence) a0);
        }
        voVar.c(spannableStringBuilder, true, true);
        this.f = false;
        vo voVar2 = this.c;
        if (z2) {
            voVar2.setText(ki6.M0(2131750293, str));
        } else if (z3) {
            voVar2.setText(ki6.M0(2131750292, str));
            this.f = true;
        } else if (i4 > 1) {
            voVar2.setText(ki6.M0(2131750288, str));
        } else {
            int i5 = ((c15) this.e.get(0)).i;
            if (i5 == 1) {
                a02 = ki6.M0(2131750291, str);
            } else if (i5 == 2) {
                a02 = ki6.M0(2131750290, str);
            } else if (i5 == 3) {
                a02 = ki6.M0(2131750289, str);
            } else {
                int i6 = i5 % 100;
                if (i6 >= 11 && i6 <= 13) {
                    str2 = null;
                    a02 = ki6.a0(null, null, 2131750282, Integer.valueOf(i5));
                } else {
                    int i7 = i5 % 10;
                    if (i7 != 1) {
                        if (i7 != 2) {
                            if (i7 != 3) {
                                str2 = null;
                                a02 = ki6.a0(null, null, 2131750282, Integer.valueOf(i5));
                            } else {
                                str2 = null;
                                a02 = ki6.a0(null, null, 2131750284, Integer.valueOf(i5));
                            }
                        } else {
                            str2 = null;
                            a02 = ki6.a0(null, null, 2131750286, Integer.valueOf(i5));
                        }
                    } else {
                        str2 = null;
                        a02 = ki6.a0(null, null, 2131750283, Integer.valueOf(i5));
                    }
                }
                voVar2.setText(ki6.a0(str2, str2, 2131750287, a02));
            }
            str2 = str;
            voVar2.setText(ki6.a0(str2, str2, 2131750287, a02));
        }
        updateColors();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        g15.c(i).f.add(this);
        c(g15.c(i).c);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        g15.c(this.a).f.remove(this);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(48.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int i;
        this.b.setTextColor(aje.v0(null, aje.A6, false));
        if (this.f) {
            i = aje.k7;
        } else {
            i = aje.s6;
        }
        this.c.setTextColor(aje.v0(null, i, false));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
