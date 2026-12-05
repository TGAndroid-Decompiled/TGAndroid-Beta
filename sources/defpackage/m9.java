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
public final class m9 extends FrameLayout implements ez4, evb {
    public final int a;
    public final vn b;
    public final vn c;
    public final l9 d;
    public ArrayList e;
    public boolean f;

    public m9(Activity activity, int i) {
        super(activity);
        this.e = new ArrayList();
        this.a = i;
        LinearLayout l = tg4.l(activity, 1);
        vn vnVar = new vn(activity, false, false, false);
        this.b = vnVar;
        vnVar.setTextSize(pl.M(14.0f));
        vnVar.setTypeface(pl.o());
        vnVar.setTranslationY(-pl.M(1.0f));
        l.addView(vnVar, j0f.o(-1, 18));
        vn vnVar2 = new vn(activity, false, false, false);
        this.c = vnVar2;
        vnVar2.setTextSize(pl.M(13.0f));
        l.addView(vnVar2, j0f.k(2.0f, 0.0f, 2.0f, 0.0f, -1, 17));
        l9 l9Var = new l9(activity, i);
        this.d = l9Var;
        l9Var.b(299L);
        addView(l, j0f.d(-1, -2.0f, 16, 14.0f, 0.0f, 90.0f, 0.0f));
        addView(l9Var, j0f.d(-2, -2.0f, 21, 0.0f, 0.0f, 11.0f, 0.0f));
        Drawable L0 = lvb.L0(false);
        fwb M = jwb.M(lvb.i6);
        setBackground(L0);
        jwb.j(this, L0, null, M, null);
        updateColors();
        setOnClickListener(new k1(this, (byte) 4));
    }

    @Override
    public final void c(ArrayList arrayList) {
        vn vnVar;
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
            cz4 cz4Var = (cz4) this.e.get(0);
            cz4Var.getClass();
            if (cz4Var.g(ConnectionsManager.getInstance(nic.t0).getCurrentTime())) {
                l9Var.a(cz4Var.d.auction_start_date);
            } else {
                TL_stars.TL_starGiftAuctionState tL_starGiftAuctionState = cz4Var.f;
                if (tL_starGiftAuctionState != null) {
                    i = Math.max(0, tL_starGiftAuctionState.next_round_at);
                } else {
                    i = 0;
                }
                l9Var.a(i);
            }
        } else {
            l9Var.f = 0;
            l9Var.c.b();
            l9Var.a.t(ag6.M0(2131750289, null), true, true);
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
            vnVar = this.b;
            if (i2 >= size2) {
                break;
            }
            cz4 cz4Var2 = (cz4) this.e.get(i2);
            boolean g = cz4Var2.g(currentTime);
            int i3 = size2;
            long j = cz4Var2.c;
            z2 |= g;
            if (j != 0) {
                spannableStringBuilder.append((CharSequence) "*");
                spannableStringBuilder.setSpan(new pm(j, vnVar.getPaint().getFontMetricsInt()), spannableStringBuilder.length() - 1, spannableStringBuilder.length(), 33);
            }
            int d = cz4Var2.d();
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
                a03 = ag6.M0(2131750354, null);
            } else {
                str = null;
                a03 = ag6.a0(null, null, 2131750353, Integer.valueOf(i4));
            }
            spannableStringBuilder.append((CharSequence) a03);
        } else {
            str = null;
            if (i4 == 1) {
                a0 = ag6.M0(2131750372, null);
            } else {
                a0 = ag6.a0(null, null, 2131750371, Integer.valueOf(i4));
            }
            spannableStringBuilder.append((CharSequence) a0);
        }
        vnVar.c(spannableStringBuilder, true, true);
        this.f = false;
        vn vnVar2 = this.c;
        if (z2) {
            vnVar2.setText(ag6.M0(2131750366, str));
        } else if (z3) {
            vnVar2.setText(ag6.M0(2131750365, str));
            this.f = true;
        } else if (i4 > 1) {
            vnVar2.setText(ag6.M0(2131750361, str));
        } else {
            int i5 = ((cz4) this.e.get(0)).i;
            if (i5 == 1) {
                a02 = ag6.M0(2131750364, str);
            } else if (i5 == 2) {
                a02 = ag6.M0(2131750363, str);
            } else if (i5 == 3) {
                a02 = ag6.M0(2131750362, str);
            } else {
                int i6 = i5 % 100;
                if (i6 >= 11 && i6 <= 13) {
                    str2 = null;
                    a02 = ag6.a0(null, null, 2131750355, Integer.valueOf(i5));
                } else {
                    int i7 = i5 % 10;
                    if (i7 != 1) {
                        if (i7 != 2) {
                            if (i7 != 3) {
                                str2 = null;
                                a02 = ag6.a0(null, null, 2131750355, Integer.valueOf(i5));
                            } else {
                                str2 = null;
                                a02 = ag6.a0(null, null, 2131750357, Integer.valueOf(i5));
                            }
                        } else {
                            str2 = null;
                            a02 = ag6.a0(null, null, 2131750359, Integer.valueOf(i5));
                        }
                    } else {
                        str2 = null;
                        a02 = ag6.a0(null, null, 2131750356, Integer.valueOf(i5));
                    }
                }
                vnVar2.setText(ag6.a0(str2, str2, 2131750360, a02));
            }
            str2 = str;
            vnVar2.setText(ag6.a0(str2, str2, 2131750360, a02));
        }
        updateColors();
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        int i = this.a;
        gz4.c(i).f.add(this);
        c(gz4.c(i).c);
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        gz4.c(this.a).f.remove(this);
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(pl.M(48.0f), 1073741824));
    }

    @Override
    public final void updateColors() {
        int i;
        this.b.setTextColor(lvb.w0(null, lvb.G6, false));
        if (this.f) {
            i = lvb.q7;
        } else {
            i = lvb.y6;
        }
        this.c.setTextColor(lvb.w0(null, i, false));
        invalidate();
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
    }
}
