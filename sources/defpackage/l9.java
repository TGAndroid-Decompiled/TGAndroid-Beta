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
public final class l9 extends FrameLayout implements ay4, xsb {
    public final int a;
    public final hn b;
    public final hn c;
    public final k9 d;
    public ArrayList e;
    public boolean f;

    public l9(Activity activity, int i) {
        super(activity);
        this.e = new ArrayList();
        this.a = i;
        LinearLayout l = nf4.l(activity, 1);
        hn hnVar = new hn(activity, false, false, false);
        this.b = hnVar;
        hnVar.setTextSize(gl.M(14.0f));
        hnVar.setTypeface(gl.o());
        hnVar.setTranslationY(-gl.M(1.0f));
        l.addView(hnVar, vxe.o(-1, 18));
        hn hnVar2 = new hn(activity, false, false, false);
        this.c = hnVar2;
        hnVar2.setTextSize(gl.M(13.0f));
        l.addView(hnVar2, vxe.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 17));
        k9 k9Var = new k9(activity, i);
        this.d = k9Var;
        k9Var.b(299L);
        addView(l, vxe.d(-1, -2.0f, 16, 14.0f, 0.0f, 90.0f, 0.0f));
        addView(k9Var, vxe.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        Drawable L0 = etb.L0(false);
        ytb M = cub.M(etb.i6);
        setBackground(L0);
        cub.j(this, L0, null, M, null);
        updateColors();
        setOnClickListener(new k1(this, (byte) 4));
    }

    @Override
    public final void c(ArrayList arrayList) {
        hn hnVar;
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
        k9 k9Var = this.d;
        if (size == 1) {
            yx4 yx4Var = (yx4) this.e.get(0);
            yx4Var.getClass();
            if (yx4Var.g(ConnectionsManager.getInstance(dgc.t0).getCurrentTime())) {
                k9Var.a(yx4Var.d.auction_start_date);
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = yx4Var.f;
                if (tL_starGiftAuctionState != null) {
                    i = Math.max(0, tL_starGiftAuctionState.next_round_at);
                } else {
                    i = 0;
                }
                k9Var.a(i);
            }
        } else {
            k9Var.f = 0;
            k9Var.c.b();
            k9Var.a.t(ue6.M0(2131750289, null), true, true);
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
            hnVar = this.b;
            if (i2 >= size2) {
                break;
            }
            yx4 yx4Var2 = (yx4) this.e.get(i2);
            boolean g = yx4Var2.g(currentTime);
            int i3 = size2;
            long j = yx4Var2.c;
            z2 |= g;
            if (j != 0) {
                spannableStringBuilder.append((CharSequence) "*");
                spannableStringBuilder.setSpan(new gm(j, hnVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            }
            int d = yx4Var2.d();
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
                a03 = ue6.M0(2131750354, null);
            } else {
                str = null;
                a03 = ue6.a0(null, null, 2131750353, Integer.valueOf(i4));
            }
            spannableStringBuilder.append((CharSequence) a03);
        } else {
            str = null;
            if (i4 == 1) {
                a0 = ue6.M0(2131750372, null);
            } else {
                a0 = ue6.a0(null, null, 2131750371, Integer.valueOf(i4));
            }
            spannableStringBuilder.append((CharSequence) a0);
        }
        hnVar.c(spannableStringBuilder, true, true);
        this.f = false;
        hn hnVar2 = this.c;
        if (z2) {
            hnVar2.setText(ue6.M0(2131750366, str));
        } else if (z3) {
            hnVar2.setText(ue6.M0(2131750365, str));
            this.f = true;
        } else if (i4 > 1) {
            hnVar2.setText(ue6.M0(2131750361, str));
        } else {
            int i5 = ((yx4) this.e.get(0)).i;
            if (i5 == 1) {
                a02 = ue6.M0(2131750364, str);
            } else if (i5 == 2) {
                a02 = ue6.M0(2131750363, str);
            } else if (i5 == 3) {
                a02 = ue6.M0(2131750362, str);
            } else {
                int i6 = i5 % 100;
                if (i6 >= 11 && i6 <= 13) {
                    str2 = null;
                    a02 = ue6.a0(null, null, 2131750355, Integer.valueOf(i5));
                } else {
                    int i7 = i5 % 10;
                    if (i7 != 1) {
                        if (i7 != 2) {
                            if (i7 != 3) {
                                str2 = null;
                                a02 = ue6.a0(null, null, 2131750355, Integer.valueOf(i5));
                            } else {
                                str2 = null;
                                a02 = ue6.a0(null, null, 2131750357, Integer.valueOf(i5));
                            }
                        } else {
                            str2 = null;
                            a02 = ue6.a0(null, null, 2131750359, Integer.valueOf(i5));
                        }
                    } else {
                        str2 = null;
                        a02 = ue6.a0(null, null, 2131750356, Integer.valueOf(i5));
                    }
                }
                hnVar2.setText(ue6.a0(str2, str2, 2131750360, a02));
            }
            str2 = str;
            hnVar2.setText(ue6.a0(str2, str2, 2131750360, a02));
        }
        updateColors();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        cy4.c(i).f.add(this);
        c(cy4.c(i).c);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        cy4.c(this.a).f.remove(this);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(gl.M(48.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int i;
        this.b.setTextColor(etb.w0(null, etb.G6, false));
        if (this.f) {
            i = etb.q7;
        } else {
            i = etb.y6;
        }
        this.c.setTextColor(etb.w0(null, i, false));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
