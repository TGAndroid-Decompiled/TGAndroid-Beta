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
public final class o9 extends FrameLayout implements d05, xxb {
    public final int a;
    public final jo b;
    public final jo c;
    public final n9 d;
    public ArrayList e;
    public boolean f;

    public o9(Activity activity, int i) {
        super(activity);
        this.e = new ArrayList();
        this.a = i;
        LinearLayout k = zu2.k(activity, 1);
        jo joVar = new jo(activity, false, false, false);
        this.b = joVar;
        joVar.setTextSize(bm.M(14.0f));
        joVar.setTypeface(bm.o());
        joVar.setTranslationY(-bm.M(1.0f));
        k.addView(joVar, j3f.o(-1, 18));
        jo joVar2 = new jo(activity, false, false, false);
        this.c = joVar2;
        joVar2.setTextSize(bm.M(13.0f));
        k.addView(joVar2, j3f.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 17));
        n9 n9Var = new n9(activity, i);
        this.d = n9Var;
        n9Var.b(299L);
        addView(k, j3f.d(-1, -2.0f, 16, 14.0f, 0.0f, 90.0f, 0.0f));
        addView(n9Var, j3f.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        Drawable K0 = eyb.K0(false);
        czb M = gzb.M(eyb.c6);
        setBackground(K0);
        gzb.j(this, K0, null, M, null);
        updateColors();
        setOnClickListener(new k1(this, (byte) 4));
    }

    @Override
    public final void c(ArrayList arrayList) {
        jo joVar;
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
            b05 b05Var = (b05) this.e.get(0);
            b05Var.getClass();
            if (b05Var.g(ConnectionsManager.getInstance(glc.t0).getCurrentTime())) {
                n9Var.a(b05Var.d.auction_start_date);
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = b05Var.f;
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
            n9Var.a.t(ii6.M0(2131750287, null), true, true);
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
            joVar = this.b;
            if (i2 >= size2) {
                break;
            }
            b05 b05Var2 = (b05) this.e.get(i2);
            boolean g = b05Var2.g(currentTime);
            int i3 = size2;
            long j = b05Var2.c;
            z2 |= g;
            if (j != 0) {
                spannableStringBuilder.append((CharSequence) "*");
                spannableStringBuilder.setSpan(new bn(j, joVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            }
            int d = b05Var2.d();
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
                a03 = ii6.M0(2131750352, null);
            } else {
                str = null;
                a03 = ii6.a0(null, null, 2131750351, Integer.valueOf(i4));
            }
            spannableStringBuilder.append((CharSequence) a03);
        } else {
            str = null;
            if (i4 == 1) {
                a0 = ii6.M0(2131750370, null);
            } else {
                a0 = ii6.a0(null, null, 2131750369, Integer.valueOf(i4));
            }
            spannableStringBuilder.append((CharSequence) a0);
        }
        joVar.c(spannableStringBuilder, true, true);
        this.f = false;
        jo joVar2 = this.c;
        if (z2) {
            joVar2.setText(ii6.M0(2131750364, str));
        } else if (z3) {
            joVar2.setText(ii6.M0(2131750363, str));
            this.f = true;
        } else if (i4 > 1) {
            joVar2.setText(ii6.M0(2131750359, str));
        } else {
            int i5 = ((b05) this.e.get(0)).i;
            if (i5 == 1) {
                a02 = ii6.M0(2131750362, str);
            } else if (i5 == 2) {
                a02 = ii6.M0(2131750361, str);
            } else if (i5 == 3) {
                a02 = ii6.M0(2131750360, str);
            } else {
                int i6 = i5 % 100;
                if (i6 >= 11 && i6 <= 13) {
                    str2 = null;
                    a02 = ii6.a0(null, null, 2131750353, Integer.valueOf(i5));
                } else {
                    int i7 = i5 % 10;
                    if (i7 != 1) {
                        if (i7 != 2) {
                            if (i7 != 3) {
                                str2 = null;
                                a02 = ii6.a0(null, null, 2131750353, Integer.valueOf(i5));
                            } else {
                                str2 = null;
                                a02 = ii6.a0(null, null, 2131750355, Integer.valueOf(i5));
                            }
                        } else {
                            str2 = null;
                            a02 = ii6.a0(null, null, 2131750357, Integer.valueOf(i5));
                        }
                    } else {
                        str2 = null;
                        a02 = ii6.a0(null, null, 2131750354, Integer.valueOf(i5));
                    }
                }
                joVar2.setText(ii6.a0(str2, str2, 2131750358, a02));
            }
            str2 = str;
            joVar2.setText(ii6.a0(str2, str2, 2131750358, a02));
        }
        updateColors();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        f05.c(i).f.add(this);
        c(f05.c(i).c);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        f05.c(this.a).f.remove(this);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(bm.M(48.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int i;
        this.b.setTextColor(eyb.v0(null, eyb.A6, false));
        if (this.f) {
            i = eyb.k7;
        } else {
            i = eyb.s6;
        }
        this.c.setTextColor(eyb.v0(null, i, false));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
