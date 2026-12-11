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
public final class n9 extends FrameLayout implements mz4, bwb {
    public final int a;
    public final io b;
    public final io c;
    public final m9 d;
    public ArrayList e;
    public boolean f;

    public n9(Activity activity, int i) {
        super(activity);
        this.e = new ArrayList();
        this.a = i;
        LinearLayout l = ku2.l(activity, 1);
        io ioVar = new io(activity, false, false, false);
        this.b = ioVar;
        ioVar.setTextSize(am.M(14.0f));
        ioVar.setTypeface(am.o());
        ioVar.setTranslationY(-am.M(1.0f));
        l.addView(ioVar, b1f.o(-1, 18));
        io ioVar2 = new io(activity, false, false, false);
        this.c = ioVar2;
        ioVar2.setTextSize(am.M(13.0f));
        l.addView(ioVar2, b1f.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 17));
        m9 m9Var = new m9(activity, i);
        this.d = m9Var;
        m9Var.b(299L);
        addView(l, b1f.d(-1, -2.0f, 16, 14.0f, 0.0f, 90.0f, 0.0f));
        addView(m9Var, b1f.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        Drawable M0 = jwb.M0(false);
        dxb M = hxb.M(jwb.i6);
        setBackground(M0);
        hxb.j(this, M0, null, M, null);
        updateColors();
        setOnClickListener(new k1(this, (byte) 4));
    }

    @Override
    public final void c(ArrayList arrayList) {
        io ioVar;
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
        m9 m9Var = this.d;
        if (size == 1) {
            kz4 kz4Var = (kz4) this.e.get(0);
            kz4Var.getClass();
            if (kz4Var.g(ConnectionsManager.getInstance(djc.t0).getCurrentTime())) {
                m9Var.a(kz4Var.d.auction_start_date);
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = kz4Var.f;
                if (tL_starGiftAuctionState != null) {
                    i = Math.max(0, tL_starGiftAuctionState.next_round_at);
                } else {
                    i = 0;
                }
                m9Var.a(i);
            }
        } else {
            m9Var.f = 0;
            m9Var.c.b();
            m9Var.a.t(jh6.M0(2131750291, null), true, true);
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
            ioVar = this.b;
            if (i2 >= size2) {
                break;
            }
            kz4 kz4Var2 = (kz4) this.e.get(i2);
            boolean g = kz4Var2.g(currentTime);
            int i3 = size2;
            long j = kz4Var2.c;
            z2 |= g;
            if (j != 0) {
                spannableStringBuilder.append((CharSequence) "*");
                spannableStringBuilder.setSpan(new an(j, ioVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            }
            int d = kz4Var2.d();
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
                a03 = jh6.M0(2131750356, null);
            } else {
                str = null;
                a03 = jh6.a0(null, null, 2131750355, Integer.valueOf(i4));
            }
            spannableStringBuilder.append((CharSequence) a03);
        } else {
            str = null;
            if (i4 == 1) {
                a0 = jh6.M0(2131750374, null);
            } else {
                a0 = jh6.a0(null, null, 2131750373, Integer.valueOf(i4));
            }
            spannableStringBuilder.append((CharSequence) a0);
        }
        ioVar.c(spannableStringBuilder, true, true);
        this.f = false;
        io ioVar2 = this.c;
        if (z2) {
            ioVar2.setText(jh6.M0(2131750368, str));
        } else if (z3) {
            ioVar2.setText(jh6.M0(2131750367, str));
            this.f = true;
        } else if (i4 > 1) {
            ioVar2.setText(jh6.M0(2131750363, str));
        } else {
            int i5 = ((kz4) this.e.get(0)).i;
            if (i5 == 1) {
                a02 = jh6.M0(2131750366, str);
            } else if (i5 == 2) {
                a02 = jh6.M0(2131750365, str);
            } else if (i5 == 3) {
                a02 = jh6.M0(2131750364, str);
            } else {
                int i6 = i5 % 100;
                if (i6 >= 11 && i6 <= 13) {
                    str2 = null;
                    a02 = jh6.a0(null, null, 2131750357, Integer.valueOf(i5));
                } else {
                    int i7 = i5 % 10;
                    if (i7 != 1) {
                        if (i7 != 2) {
                            if (i7 != 3) {
                                str2 = null;
                                a02 = jh6.a0(null, null, 2131750357, Integer.valueOf(i5));
                            } else {
                                str2 = null;
                                a02 = jh6.a0(null, null, 2131750359, Integer.valueOf(i5));
                            }
                        } else {
                            str2 = null;
                            a02 = jh6.a0(null, null, 2131750361, Integer.valueOf(i5));
                        }
                    } else {
                        str2 = null;
                        a02 = jh6.a0(null, null, 2131750358, Integer.valueOf(i5));
                    }
                }
                ioVar2.setText(jh6.a0(str2, str2, 2131750362, a02));
            }
            str2 = str;
            ioVar2.setText(jh6.a0(str2, str2, 2131750362, a02));
        }
        updateColors();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        oz4.c(i).f.add(this);
        c(oz4.c(i).c);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        oz4.c(this.a).f.remove(this);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(am.M(48.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int i;
        this.b.setTextColor(jwb.x0(null, jwb.G6, false));
        if (this.f) {
            i = jwb.q7;
        } else {
            i = jwb.y6;
        }
        this.c.setTextColor(jwb.x0(null, i, false));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
