package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Typeface;
import android.os.SystemClock;
import android.text.Layout;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.view.View;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class h02 extends View {
    public StaticLayout H;
    public float I;
    public TextPaint J;
    public final float K;
    public float L;
    public StaticLayout M;
    public String N;
    public int O;
    public final ChatActivityEnterView P;
    public boolean a;
    public boolean b;
    public String c;
    public long d;
    public long e;
    public long f;
    public long h;
    public long n;
    public boolean r;
    public final SpannableStringBuilder s;
    public final SpannableStringBuilder w;
    public SpannableStringBuilder x;
    public StaticLayout y;

    public h02(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.P = chatActivityEnterView;
        this.s = new SpannableStringBuilder();
        this.w = new SpannableStringBuilder();
        this.x = new SpannableStringBuilder();
        this.K = nm.M(15.0f);
    }

    public final StaticLayout a() {
        String spannableStringBuilder = this.x.toString();
        if (this.M == null || this.O != getMeasuredWidth() || !spannableStringBuilder.equals(this.N)) {
            this.N = spannableStringBuilder;
            this.O = getMeasuredWidth();
            this.M = new StaticLayout(spannableStringBuilder, this.J, this.O, Layout.Alignment.ALIGN_NORMAL, 1.0f, 0.0f, false);
        }
        return this.M;
    }

    public final void b(long j) {
        this.a = true;
        long currentTimeMillis = System.currentTimeMillis() - j;
        this.d = currentTimeMillis;
        this.h = j;
        this.f = currentTimeMillis;
        invalidate();
    }

    public final void c() {
        if (this.a) {
            this.a = false;
            if (this.d > 0) {
                this.e = System.currentTimeMillis();
            }
            invalidate();
        }
        this.f = 0L;
    }

    public float getLeftProperty() {
        return this.L;
    }

    @Override
    public final void onDraw(Canvas canvas) {
        long j;
        long j2;
        SpannableStringBuilder spannableStringBuilder;
        long min;
        String str;
        int threadMessageId;
        int i;
        int i2;
        TextPaint textPaint = this.J;
        ChatActivityEnterView chatActivityEnterView = this.P;
        if (textPaint == null) {
            TextPaint textPaint2 = new TextPaint(1);
            this.J = textPaint2;
            textPaint2.setTextSize(nm.M(14.0f));
            this.J.setTypeface(nm.o());
            this.J.setFontFeatureSettings("tnum");
            TextPaint textPaint3 = this.J;
            int i3 = aje.A6;
            float f = ChatActivityEnterView.s9;
            textPaint3.setColor(chatActivityEnterView.M0(i3));
        }
        long currentTimeMillis = System.currentTimeMillis();
        if (this.a) {
            if (this.r) {
                j = this.h;
            } else {
                j = currentTimeMillis - this.d;
            }
        } else {
            j = this.e - this.d;
        }
        long j3 = j / 1000;
        int i4 = ((int) (j % 1000)) / 10;
        long j4 = 0;
        if (chatActivityEnterView.g1 && j >= 59500 && !this.b) {
            chatActivityEnterView.v3 = -1.0f;
            if (chatActivityEnterView.o3()) {
                chatActivityEnterView.T2(true);
            }
            yz1 yz1Var = chatActivityEnterView.R3;
            if (chatActivityEnterView.S) {
                i2 = Integer.MAX_VALUE;
            } else {
                i2 = 0;
            }
            yz1Var.h1(3, 0, i2, chatActivityEnterView.G8, 0L, true);
            cy1 cy1Var = chatActivityEnterView.N0;
            chatActivityEnterView.G8 = 0L;
            cy1Var.setEffect(0L);
            this.b = true;
        }
        if (this.a && currentTimeMillis > this.f + 5000) {
            this.f = currentTimeMillis;
            gj7 w1 = gj7.w1(chatActivityEnterView.U);
            long j5 = chatActivityEnterView.I3;
            threadMessageId = chatActivityEnterView.getThreadMessageId();
            long j6 = threadMessageId;
            if (chatActivityEnterView.g1) {
                i = 7;
            } else {
                i = 1;
            }
            w1.W4(i, 0, j5, j6, null);
        }
        long j7 = (int) j3;
        Typeface typeface = nm.a;
        StringBuilder sb = new StringBuilder();
        long j8 = j7 / 60;
        if (j8 >= 60) {
            sb.append(j8 / 60);
            sb.append(":");
            nm.s2(j8 % 60, sb);
            sb.append(":");
            nm.s2(j7 % 60, sb);
            sb.append(",");
            sb.append(i4 / 10);
        } else {
            sb.append(j8);
            sb.append(":");
            nm.s2(j7 % 60, sb);
            sb.append(",");
            sb.append(i4 / 10);
        }
        String sb2 = sb.toString();
        if (sb2.length() >= 3 && (str = this.c) != null && str.length() >= 3 && sb2.length() == this.c.length() && sb2.charAt(sb2.length() - 3) != this.c.charAt(sb2.length() - 3)) {
            int length = sb2.length();
            SpannableStringBuilder spannableStringBuilder2 = this.s;
            spannableStringBuilder2.clear();
            SpannableStringBuilder spannableStringBuilder3 = this.w;
            spannableStringBuilder3.clear();
            this.x.clear();
            spannableStringBuilder2.append((CharSequence) sb2);
            spannableStringBuilder3.append((CharSequence) this.c);
            this.x.append((CharSequence) sb2);
            int i5 = -1;
            int i6 = -1;
            int i7 = 0;
            int i8 = 0;
            int i9 = 0;
            while (true) {
                j2 = j4;
                if (i7 >= length - 1) {
                    break;
                }
                if (this.c.charAt(i7) != sb2.charAt(i7)) {
                    if (i9 == 0) {
                        i6 = i7;
                    }
                    i9++;
                    if (i8 != 0) {
                        a03 a03Var = new a03((byte) 1);
                        if (i7 == length - 2) {
                            i8++;
                        }
                        int i10 = i8 + i5;
                        spannableStringBuilder2.setSpan(a03Var, i5, i10, 33);
                        spannableStringBuilder3.setSpan(a03Var, i5, i10, 33);
                        i8 = 0;
                    }
                } else {
                    if (i8 == 0) {
                        i5 = i7;
                    }
                    i8++;
                    if (i9 != 0) {
                        this.x.setSpan(new a03((byte) 1), i6, i9 + i6, 33);
                        i9 = 0;
                    }
                }
                i7++;
                j4 = j2;
            }
            if (i8 != 0) {
                a03 a03Var2 = new a03((byte) 1);
                int i11 = i8 + i5 + 1;
                spannableStringBuilder2.setSpan(a03Var2, i5, i11, 33);
                spannableStringBuilder3.setSpan(a03Var2, i5, i11, 33);
            }
            if (i9 != 0) {
                this.x.setSpan(new a03((byte) 1), i6, i9 + i6, 33);
            }
            TextPaint textPaint4 = this.J;
            int measuredWidth = getMeasuredWidth();
            Layout.Alignment alignment = Layout.Alignment.ALIGN_NORMAL;
            this.y = new StaticLayout(spannableStringBuilder2, textPaint4, measuredWidth, alignment, 1.0f, 0.0f, false);
            this.H = new StaticLayout(spannableStringBuilder3, this.J, getMeasuredWidth(), alignment, 1.0f, 0.0f, false);
            this.I = 1.0f;
        } else {
            j2 = 0;
            SpannableStringBuilder spannableStringBuilder4 = this.x;
            if (spannableStringBuilder4 == null) {
                spannableStringBuilder4 = new SpannableStringBuilder(sb2);
                this.x = spannableStringBuilder4;
            }
            if (spannableStringBuilder4.length() != 0 && this.x.length() == sb2.length()) {
                this.x.replace(spannableStringBuilder.length() - 1, this.x.length(), (CharSequence) sb2, (sb2.length() - 1) - (sb2.length() - this.x.length()), sb2.length());
            } else {
                this.x.clear();
                this.x.append((CharSequence) sb2);
            }
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long j9 = this.n;
        if (j9 == j2) {
            min = 16;
        } else {
            min = Math.min(50L, elapsedRealtime - j9);
        }
        this.n = elapsedRealtime;
        float f2 = this.I;
        if (f2 != 0.0f) {
            float f3 = f2 - (((float) min) / 116.0f);
            this.I = f3;
            if (f3 < 0.0f) {
                this.I = 0.0f;
            }
        }
        float measuredHeight = getMeasuredHeight() / 2;
        if (this.I == 0.0f) {
            this.x.clearSpans();
            StaticLayout a = a();
            canvas.save();
            g59.m(a.getHeight(), 2.0f, measuredHeight, 0.0f, canvas);
            a.draw(canvas);
            canvas.restore();
            this.L = a.getLineWidth(0) + 0.0f;
        } else {
            StaticLayout staticLayout = this.y;
            float f4 = this.K;
            if (staticLayout != null) {
                canvas.save();
                this.J.setAlpha((int) ((1.0f - this.I) * 255.0f));
                canvas.translate(0.0f, (measuredHeight - (this.y.getHeight() / 2.0f)) - (this.I * f4));
                this.y.draw(canvas);
                canvas.restore();
            }
            if (this.H != null) {
                canvas.save();
                this.J.setAlpha((int) (this.I * 255.0f));
                canvas.translate(0.0f, rh4.z(1.0f, this.I, f4, measuredHeight - (this.H.getHeight() / 2.0f)));
                this.H.draw(canvas);
                canvas.restore();
            }
            canvas.save();
            this.J.setAlpha(255);
            StaticLayout a2 = a();
            g59.m(a2.getHeight(), 2.0f, measuredHeight, 0.0f, canvas);
            a2.draw(canvas);
            canvas.restore();
            this.L = a2.getLineWidth(0) + 0.0f;
        }
        this.c = sb2;
        if ((this.a || this.I != 0.0f) && !this.r) {
            invalidate();
        }
    }

    public void setExternalFrameClock(boolean z) {
        this.r = z;
        this.n = SystemClock.elapsedRealtime();
        invalidate();
    }
}
