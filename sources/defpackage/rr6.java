package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.RectF;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;
import org.telegram.ui.ActionBar.e;
public final class rr6 extends FrameLayout {
    public int H;
    public float I;
    public float J;
    public boolean K;
    public boolean L;
    public boolean M;
    public final are N;
    public final sr6 O;
    public int a;
    public final LinearLayout b;
    public final TextView c;
    public final TextView d;
    public final LinearLayout e;
    public final TextView f;
    public final TextView h;
    public o2c n;
    public int r;
    public final Paint s;
    public final Paint w;
    public final RectF x;
    public final ImageView y;

    public rr6(sr6 sr6Var, Context context) {
        super(context);
        this.O = sr6Var;
        this.s = new Paint(1);
        Paint paint = new Paint(1);
        this.w = paint;
        this.x = new RectF();
        this.I = 1.0f;
        this.N = new are();
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeCap(Paint.Cap.ROUND);
        LinearLayout linearLayout = new LinearLayout(context);
        this.b = linearLayout;
        linearLayout.setOrientation(1);
        addView(linearLayout, euh.d(-1, -2.0f, 16, 64.0f, 0.0f, 30.0f, 0.0f));
        TextView textView = new TextView(context);
        this.c = textView;
        textView.setTextSize(1, 16.0f);
        int i = yle.A6;
        ane.X(textView, i, null);
        textView.setLines(1);
        TextUtils.TruncateAt truncateAt = TextUtils.TruncateAt.END;
        textView.setEllipsize(truncateAt);
        linearLayout.addView(textView, euh.o(-1, -2));
        TextView textView2 = new TextView(context);
        this.d = textView2;
        textView2.setTextSize(1, 13.0f);
        int i2 = yle.s6;
        ane.X(textView2, i2, null);
        linearLayout.addView(textView2, euh.k(0.0f, 4.33f, 0.0f, 0.0f, -1, -2));
        ImageView imageView = new ImageView(context);
        this.y = imageView;
        imageView.setImageDrawable(context.getDrawable(2131231253));
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        ane.s(imageView, yle.Di, null, PorterDuff.Mode.SRC_ATOP);
        imageView.setOnClickListener(new cr6(this, (byte) 1));
        int i3 = yle.c6;
        qw9 d0 = yle.d0(yle.v0(null, i3, false), 1, -1);
        wme M = ane.M(i3);
        imageView.setBackground(d0);
        ane.j(imageView, d0, null, M, null);
        addView(imageView, euh.d(48, 48.0f, 21, 0.0f, 0.0f, 8.0f, 0.0f));
        ane.h(yle.X5, null, this);
        setWillNotDraw(false);
        LinearLayout linearLayout2 = new LinearLayout(context);
        this.e = linearLayout2;
        linearLayout2.setOrientation(1);
        TextView textView3 = new TextView(context);
        this.f = textView3;
        textView3.setTextSize(1, 16.0f);
        ane.X(textView3, i, null);
        textView3.setLines(1);
        textView3.setEllipsize(truncateAt);
        textView3.setTypeface(nm.o());
        textView3.setGravity(5);
        linearLayout2.addView(textView3, euh.r(-1, -2, 5));
        TextView textView4 = new TextView(context);
        this.h = textView4;
        textView4.setTextSize(1, 13.0f);
        ane.X(textView4, i2, null);
        textView4.setGravity(5);
        linearLayout2.addView(textView4, euh.t(-1, -2, 5, 0, 1, 0, 0));
        addView(linearLayout2, euh.d(-2, -2.0f, 21, 0.0f, 0.0f, 18.0f, 0.0f));
        linearLayout2.setVisibility(8);
    }

    public final int a(float f, int i) {
        o2c o2cVar = this.n;
        if (o2cVar != null && o2cVar.subscription_pricing != null) {
            return yle.v0(null, yle.dk, false);
        }
        if (i == 3) {
            return yle.v0(null, yle.ea, false);
        }
        if (i == 1) {
            if (f > 0.5f) {
                return so2.f(1.0f - ((f - 0.5f) / 0.5f), yle.v0(null, yle.ha, false), yle.v0(null, yle.ia, false));
            }
            return so2.f(1.0f - (f / 0.5f), yle.v0(null, yle.ia, false), yle.v0(null, yle.ea, false));
        } else if (i == 2) {
            return yle.v0(null, yle.ia, false);
        } else {
            if (i == 4) {
                return yle.v0(null, yle.P8, false);
            }
            return yle.v0(null, yle.xi, false);
        }
    }

    public final void b(o2c o2cVar, int i) {
        int i2;
        String str;
        int i3;
        int i4;
        int i5;
        this.M = false;
        o2c o2cVar2 = this.n;
        if (o2cVar2 == null || o2cVar == null || !o2cVar2.link.equals(o2cVar.link)) {
            this.a = -1;
            this.I = 1.0f;
        }
        this.n = o2cVar;
        this.r = i;
        if (o2cVar == null) {
            return;
        }
        int M = nm.M(30.0f);
        jtc jtcVar = o2cVar.subscription_pricing;
        ImageView imageView = this.y;
        LinearLayout linearLayout = this.e;
        if (jtcVar != null) {
            linearLayout.setVisibility(0);
            imageView.setVisibility(8);
            SpannableStringBuilder j1 = l9b.j1(false, "⭐️ ".concat(fj6.E(o2cVar.subscription_pricing.amount, ',')), 0.75f, null);
            TextView textView = this.f;
            textView.setText(j1);
            int i6 = o2cVar.subscription_pricing.period;
            TextView textView2 = this.h;
            if (i6 == 2592000) {
                textView2.setText(fj6.M0(2131744476, null));
            } else if (i6 == 300) {
                textView2.setText("per 5 minutes");
            } else if (i6 == 60) {
                textView2.setText("each minute");
            }
            M = nm.M(28.0f) + ((int) Math.max(an5.h(textView.getText(), textView.getPaint()), an5.h(textView2.getText(), textView2.getPaint())));
        } else {
            linearLayout.setVisibility(8);
            imageView.setVisibility(8);
        }
        ((ViewGroup.MarginLayoutParams) this.b.getLayoutParams()).rightMargin = M;
        boolean isEmpty = TextUtils.isEmpty(o2cVar.title);
        sr6 sr6Var = this.O;
        TextView textView3 = this.c;
        if (!isEmpty) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(o2cVar.title);
            oz3.l(spannableStringBuilder, textView3.getPaint().getFontMetricsInt(), false);
            textView3.setText(spannableStringBuilder);
        } else if (o2cVar.link.startsWith("https://t.me/+")) {
            StringBuilder sb = new StringBuilder();
            i2 = ((e) sr6Var).currentAccount;
            sb.append(mk7.w1(i2).S2);
            sb.append("/");
            sb.append(o2cVar.link.substring(14));
            textView3.setText(sb.toString());
        } else {
            boolean startsWith = o2cVar.link.startsWith("https://t.me/joinchat/");
            String str2 = o2cVar.link;
            if (startsWith) {
                textView3.setText(str2.substring(22));
            } else {
                boolean startsWith2 = str2.startsWith("https://");
                String str3 = o2cVar.link;
                if (startsWith2) {
                    textView3.setText(str3.substring(8));
                } else {
                    textView3.setText(str3);
                }
            }
        }
        int i7 = o2cVar.usage;
        int i8 = 2131747723;
        if (i7 == 0 && o2cVar.usage_limit == 0 && o2cVar.requested == 0) {
            if (o2cVar.subscription_pricing != null) {
                i5 = 2131747721;
            } else {
                i5 = 2131747723;
            }
            str = fj6.M0(i5, null);
        } else {
            int i9 = o2cVar.usage_limit;
            if (i9 > 0 && i7 == 0 && !o2cVar.expired && !o2cVar.revoked) {
                str = fj6.G(i9, "CanJoin", new Object[0]);
            } else if (i9 > 0 && o2cVar.expired && o2cVar.revoked) {
                str = fj6.G(i7, "PeopleJoined", new Object[0]) + ", " + fj6.G(o2cVar.usage_limit - o2cVar.usage, "PeopleJoinedRemaining", new Object[0]);
            } else {
                if (i7 > 0) {
                    str = fj6.G(i7, "PeopleJoined", new Object[0]);
                } else {
                    str = "";
                }
                if (o2cVar.requested > 0) {
                    if (o2cVar.usage > 0) {
                        str = str.concat(", ");
                    }
                    str = str.concat(fj6.G(o2cVar.requested, "JoinRequests", new Object[0]));
                }
            }
        }
        SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(str);
        if (o2cVar.permanent && !o2cVar.revoked) {
            dt3 dt3Var = new dt3();
            dt3Var.b = nm.M(1.5f);
            spannableStringBuilder2.append((CharSequence) "  .  ").setSpan(dt3Var, spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
            spannableStringBuilder2.append((CharSequence) fj6.M0(2131746853, null));
        } else if (!o2cVar.expired && !o2cVar.revoked) {
            if (o2cVar.expire_date > 0) {
                dt3 dt3Var2 = new dt3();
                dt3Var2.b = nm.M(1.5f);
                spannableStringBuilder2.append((CharSequence) "  .  ").setSpan(dt3Var2, spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
                long currentTimeMillis = (o2cVar.expire_date * 1000) - ((sr6Var.r0 * 1000) + System.currentTimeMillis());
                if (currentTimeMillis < 0) {
                    currentTimeMillis = 0;
                }
                if (currentTimeMillis > 86400000) {
                    spannableStringBuilder2.append((CharSequence) fj6.G((int) (currentTimeMillis / 86400000), "DaysLeft", new Object[0]));
                } else {
                    long j = currentTimeMillis / 1000;
                    int i10 = (int) (j % 60);
                    long j2 = j / 60;
                    Locale locale = Locale.ENGLISH;
                    spannableStringBuilder2.append((CharSequence) String.format(locale, "%02d", Integer.valueOf((int) (j2 / 60)))).append((CharSequence) String.format(locale, ":%02d", Integer.valueOf((int) (j2 % 60)))).append((CharSequence) String.format(locale, ":%02d", Integer.valueOf(i10)));
                    this.M = true;
                }
            }
        } else {
            if (o2cVar.revoked && o2cVar.usage == 0) {
                if (o2cVar.subscription_pricing != null) {
                    i8 = 2131747721;
                }
                String M0 = fj6.M0(i8, null);
                spannableStringBuilder2.clear();
                spannableStringBuilder2.append((CharSequence) M0);
            }
            dt3 dt3Var3 = new dt3();
            dt3Var3.b = nm.M(1.5f);
            spannableStringBuilder2.append((CharSequence) "  .  ").setSpan(dt3Var3, spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
            boolean z = o2cVar.revoked;
            if (!z && (i4 = o2cVar.usage_limit) > 0 && o2cVar.usage >= i4) {
                spannableStringBuilder2.append((CharSequence) fj6.M0(2131748536, null));
            } else {
                if (z) {
                    i3 = 2131745543;
                } else {
                    i3 = 2131750799;
                }
                spannableStringBuilder2.append((CharSequence) fj6.M0(i3, null));
            }
        }
        if (o2cVar.request_needed) {
            dt3 dt3Var4 = new dt3();
            dt3Var4.b = nm.M(1.5f);
            spannableStringBuilder2.append((CharSequence) "  .  ").setSpan(dt3Var4, spannableStringBuilder2.length() - 3, spannableStringBuilder2.length() - 2, 0);
            spannableStringBuilder2.append((CharSequence) fj6.M0(2131754162, null));
        }
        this.d.setText(spannableStringBuilder2);
    }

    @Override
    public final void onDraw(android.graphics.Canvas r23) {
        throw new UnsupportedOperationException("Method not decompiled: defpackage.rr6.onDraw(android.graphics.Canvas):void");
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(nm.M(60.0f), 1073741824));
        this.w.setStrokeWidth(nm.M(2.0f));
    }
}
