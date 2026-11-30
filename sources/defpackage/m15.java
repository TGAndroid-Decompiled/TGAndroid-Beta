package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.regex.Pattern;
import org.telegram.tgnet.TLRPC;
public final class m15 extends FrameLayout implements pl6, d94, qrb {
    public static final RectF W = new RectF();
    public l15 E;
    public TLRPC.TL_attachMenuBot F;
    public final TextPaint G;
    public boolean H;
    public float I;
    public boolean J;
    public float K;
    public boolean L;
    public Drawable M;
    public boolean N;
    public boolean O;
    public int P;
    public long Q;
    public boolean R;
    public int S;
    public float T;
    public TextPaint U;
    public rb0 V;
    public final TextView a;
    public final s59 b;
    public de0 c;
    public trb d;
    public final Paint e;
    public final hn f;
    public final fm0 h;
    public final fm0 n;
    public final fm0 r;
    public int s;
    public int w;
    public int x;
    public boolean y;

    public m15(Context context) {
        super(context);
        this.e = new Paint(1);
        this.h = new fm0(0, this, un.a, 320L, false);
        v43 v43Var = v43.h;
        this.n = new fm0(1, this, v43Var, 380L, false);
        this.r = new fm0(2, this, v43Var, 380L, false);
        this.T = 1.0f;
        ?? imageView = new ImageView(context);
        this.b = imageView;
        addView((View) imageView, rwe.d(44, 44.0f, 49, 0.0f, -6.0f, 0.0f, 0.0f));
        imageView.setColorFilter(new PorterDuffColorFilter(-16777216, PorterDuff.Mode.SRC_IN));
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextSize(1, 12.0f);
        textView.setSingleLine();
        textView.setLines(1);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setTypeface(hl.o());
        textView.setGravity(17);
        this.G = new TextPaint(textView.getPaint());
        addView(textView, rwe.d(-1, -2.0f, 49, 0.0f, 28.33f, 0.0f, 0.0f));
        hn hnVar = new hn(false, false, false);
        this.f = hnVar;
        hnVar.x(hl.o());
        hnVar.setCallback(this);
        hnVar.b = 17;
        hnVar.u(-1);
        hnVar.w(hl.M(10.0f));
    }

    public static m15 c(Context context, trb trbVar, l15 l15Var, int i) {
        m15 m15Var = new m15(context);
        m15Var.d = trbVar;
        m15Var.E = l15Var;
        m15Var.a.setText(xd6.M0(i, null));
        m15Var.b(false);
        m15Var.b.setLayoutParams(rwe.d(24, 24.0f, 49, 0.0f, 4.0f, 0.0f, 0.0f));
        m15Var.x = xrb.v0(xrb.Tl, trbVar);
        m15Var.s = xrb.v0(xrb.Rl, trbVar);
        m15Var.w = xrb.v0(xrb.Sl, trbVar);
        m15Var.a();
        return m15Var;
    }

    @Override
    public final void B(int i, float f, float f2, e94 e94Var) {
        if (i == 0) {
            a();
        }
        invalidate();
    }

    public final void a() {
        int i = this.x;
        int i2 = this.s;
        fm0 fm0Var = this.h;
        int f = fn2.f(fm0Var.e, i, i2);
        int f2 = fn2.f(fm0Var.e, this.x, this.w);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(f, PorterDuff.Mode.SRC_IN);
        de0 de0Var = this.c;
        if (de0Var != null && this.N) {
            de0Var.setColorFilter(porterDuffColorFilter);
            this.c.invalidate();
        }
        this.b.setColorFilter(porterDuffColorFilter);
        this.a.setTextColor(f2);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xrb.Tl));
        hashSet.add(Integer.valueOf(xrb.Rl));
        hashSet.add(Integer.valueOf(xrb.Sl));
    }

    public final void b(boolean z) {
        int i;
        boolean z2;
        TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon;
        TLRPC.Document document;
        String str;
        boolean z3 = this.h.f;
        TLRPC.TL_attachMenuBot tL_attachMenuBot = this.F;
        dkb dkbVar = null;
        boolean z4 = true;
        if (tL_attachMenuBot != null) {
            Pattern pattern = qu6.U1;
            ArrayList<TLRPC.TL_attachMenuBotIcon> arrayList = tL_attachMenuBot.icons;
            int size = arrayList.size();
            int i2 = 0;
            while (true) {
                if (i2 < size) {
                    TLRPC.TL_attachMenuBotIcon tL_attachMenuBotIcon2 = arrayList.get(i2);
                    i2++;
                    tL_attachMenuBotIcon = tL_attachMenuBotIcon2;
                    String str2 = tL_attachMenuBotIcon.name;
                    if (z3) {
                        str = "android_active_animated";
                    } else {
                        str = "android_animated";
                    }
                    if (str2.equals(str)) {
                        break;
                    }
                } else {
                    tL_attachMenuBotIcon = null;
                    break;
                }
            }
            if (tL_attachMenuBotIcon == null) {
                tL_attachMenuBotIcon = qu6.l0(this.F);
                z4 = false;
            }
            if (tL_attachMenuBotIcon != null && (document = tL_attachMenuBotIcon.icon) != null) {
                if (this.Q != document.id) {
                    de0 de0Var = this.c;
                    mp5 b = mp5.b(document);
                    mp5 b2 = mp5.b(document);
                    if (!z4) {
                        dkbVar = yp3.f(document, xrb.a7, 1.0f, null);
                    }
                    de0Var.k(b, "24_24_lastframe", b2, "24_24_lastframe", dkbVar, this.F);
                    this.Q = document.id;
                }
            } else {
                this.c.b();
            }
            a();
            return;
        }
        l15 l15Var = this.E;
        if (l15Var != null) {
            int i3 = l15Var.b;
            int i4 = l15Var.a;
            int i5 = l15Var.c;
            s59 s59Var = this.b;
            if (i5 != -1) {
                s59Var.setImageResource(i5);
                a();
                return;
            }
            if (z3) {
                i = i4;
            } else {
                i = i3;
            }
            if (l15Var.d != -1) {
                if (this.O != z3) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (this.P != i) {
                    this.P = i;
                    s59Var.f(i, 24, 24, null);
                    z2 = true;
                }
                if (z2) {
                    p59 animatedDrawable = s59Var.getAnimatedDrawable();
                    if (animatedDrawable != null) {
                        if (z3) {
                            animatedDrawable.K(this.E.d);
                            if (animatedDrawable.b0 >= this.E.e - 2) {
                                animatedDrawable.I(0, false, false);
                            }
                            int i6 = animatedDrawable.b0;
                            int i7 = this.E.d;
                            if (i6 <= i7) {
                                animatedDrawable.start();
                            } else {
                                animatedDrawable.H(i7);
                            }
                        } else {
                            int i8 = animatedDrawable.b0;
                            l15 l15Var2 = this.E;
                            if (i8 >= l15Var2.d - 1) {
                                animatedDrawable.K(l15Var2.e - 1);
                                animatedDrawable.start();
                            } else {
                                animatedDrawable.K(0);
                                animatedDrawable.H(0);
                            }
                        }
                    } else {
                        return;
                    }
                }
                this.O = z3;
            } else if (i4 != i3) {
                if (this.P != i) {
                    this.P = i;
                    s59Var.f(i, 24, 24, null);
                    s59Var.getAnimatedDrawable().h = false;
                    if (z) {
                        s59Var.getAnimatedDrawable().H(0);
                        s59Var.d();
                        return;
                    }
                    s59Var.getAnimatedDrawable().O(true, 0.99f);
                }
            } else {
                if (s59Var.getAnimatedDrawable() == null) {
                    s59Var.f(this.E.a, 24, 24, null);
                }
                p59 animatedDrawable2 = s59Var.getAnimatedDrawable();
                if (animatedDrawable2 != null) {
                    int[] iArr = animatedDrawable2.e;
                    if (this.O != z3) {
                        this.O = z3;
                        if (z3) {
                            animatedDrawable2.h = false;
                            animatedDrawable2.H(0);
                            animatedDrawable2.K(iArr[0]);
                        } else {
                            animatedDrawable2.h = true;
                            animatedDrawable2.H(iArr[0]);
                            animatedDrawable2.K(0);
                        }
                        s59Var.d();
                    }
                }
            }
        }
    }

    public final float d() {
        float measureText = this.G.measureText(this.a.getText().toString());
        return Math.min(hl.M(84.0f), (int) ((hl.S1(hl.O(16.0f), hl.M(8.0f), xxe.a((measureText - hl.M(40.0f)) / hl.M(16.0f), 0.0f, 1.0f)) * 2.0f) + measureText));
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        float width;
        float f;
        boolean z;
        if (this.H) {
            width = this.I;
        } else {
            width = getWidth();
        }
        float f2 = width;
        if (this.J) {
            f = this.K;
        } else {
            f = this.h.e;
        }
        int i = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        RectF rectF = W;
        float f3 = 1.0f;
        Paint paint = this.e;
        if (i > 0 && !this.L) {
            paint.setColor(xrb.p1(un.a.getInterpolation(f) * 0.09f, this.s));
            rectF.set(0.0f, 0.0f, f2, getHeight());
            float min = Math.min(rectF.width(), rectF.height()) / 2.0f;
            float a = xxe.a(this.T, 0.0f, 1.0f) * hl.S1(0.6f, 1.0f, f);
            canvas.save();
            canvas.scale(a, a, rectF.centerX(), rectF.centerY());
            canvas.drawRoundRect(rectF, min, min, paint);
            canvas.restore();
        }
        if (!this.y) {
            f3 = this.n.e;
        }
        float f4 = f3 * this.T;
        int i2 = (f4 > 0.0f ? 1 : (f4 == 0.0f ? 0 : -1));
        if (i2 > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            canvas.saveLayer(0.0f, 0.0f, f2, getHeight(), null);
        }
        super.dispatchDraw(canvas);
        if (i2 > 0) {
            canvas.save();
            float O = hl.O(1.33f);
            float O2 = hl.O(11.0f) + (f2 / 2.0f);
            float O3 = hl.O(10.0f);
            float O4 = hl.O(16.0f);
            hn hnVar = this.f;
            float max = Math.max(O4, hnVar.c() + hl.M(8.0f));
            float O5 = hl.O(9.333f);
            float O6 = hl.O(8.0f);
            float f5 = max / 2.0f;
            float f6 = O4 / 2.0f;
            rectF.set((O2 - f5) - O, (O3 - f6) - O, f5 + O2 + O, f6 + O3 + O);
            canvas.scale(f4, f4, O2, O3);
            canvas.drawRoundRect(rectF, O5, O5, xrb.Gm);
            rectF.inset(O, O);
            if (this.y) {
                if (this.M == null) {
                    this.M = getContext().getResources().getDrawable(2131232774).mutate();
                }
                mo8.d().f(0.0f, 0.0f, hl.M(96.0f), hl.M(16.0f));
                canvas.drawRoundRect(rectF, O6, O6, mo8.d().e());
                int O7 = (int) (O2 - hl.O(7.0f));
                int O8 = (int) (O3 - hl.O(7.0f));
                this.M.setBounds(O7, O8, hl.M(14.0f) + O7, hl.M(14.0f) + O8);
                this.M.draw(canvas);
            } else {
                paint.setColor(fn2.f(this.r.e, xrb.w0(null, xrb.Yl, false), xrb.w0(null, xrb.r7, false)));
                canvas.drawRoundRect(rectF, O6, O6, paint);
                hnVar.p(rectF);
                hnVar.draw(canvas);
            }
            canvas.restore();
        }
        if (z) {
            canvas.restore();
        }
    }

    public final void e(String str, boolean z, boolean z2) {
        this.f.t(str, z2, true);
        this.n.a(!TextUtils.isEmpty(str), z2);
        this.r.a(z, z2);
    }

    public final void f(boolean z, boolean z2) {
        Typeface o;
        this.h.a(z, z2);
        b(z2);
        if (z) {
            o = hl.o1("fonts/rextrabold.ttf");
        } else {
            o = hl.o();
        }
        this.a.setTypeface(o);
    }

    public final void g() {
        this.x = xrb.v0(xrb.Tl, this.d);
        this.s = xrb.v0(xrb.Rl, this.d);
        this.w = xrb.v0(xrb.Sl, this.d);
        a();
        invalidate();
    }

    public de0 getBackupImageView() {
        return this.c;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        if (this.R) {
            super.onMeasure(View.MeasureSpec.makeMeasureSpec(((int) d()) + this.S, 1073741824), i2);
        } else {
            super.onMeasure(i, i2);
        }
    }

    @Override
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (this.H) {
            float measuredWidth = (this.I - getMeasuredWidth()) / 2.0f;
            this.b.setTranslationX(measuredWidth);
            this.a.setTranslationX(measuredWidth);
        }
    }

    public void setAdditionalWidth(int i) {
        this.S = i;
        this.R = true;
    }

    public void setAttachScale(float f) {
        TextView textView = this.a;
        textView.setScaleX(f);
        textView.setScaleY(f);
        s59 s59Var = this.b;
        s59Var.setScaleX(f);
        s59Var.setScaleY(f);
        de0 de0Var = this.c;
        if (de0Var != null) {
            de0Var.setScaleX(f);
            this.c.setScaleY(f);
        }
        this.T = f;
        invalidate();
    }

    public void setPremiumBadge(boolean z) {
        this.y = z;
    }

    public void setSkipDrawSelector(boolean z) {
        if (this.L != z) {
            this.L = z;
            invalidate();
        }
    }

    public void setTabAnimation(l15 l15Var) {
        this.E = l15Var;
        this.F = null;
        this.P = 0;
        this.Q = 0L;
        this.b.a();
        b(false);
    }

    public void setText(CharSequence charSequence) {
        this.a.setText(charSequence);
    }

    public void setTextSizeDp(float f) {
        float M = hl.M(f);
        TextView textView = this.a;
        if (textView.getTextSize() != M) {
            textView.setTextSize(1, f);
            this.G.setTextSize(M);
        }
    }

    public void setVisualWidth(float f) {
        this.H = true;
        if (this.I != f) {
            this.I = f;
            float measuredWidth = (f - getMeasuredWidth()) / 2.0f;
            this.b.setTranslationX(measuredWidth);
            this.a.setTranslationX(measuredWidth);
            invalidate();
        }
    }

    @Override
    public final void updateColors() {
        if (this.x == xrb.v0(xrb.Tl, this.d) && this.s == xrb.v0(xrb.Rl, this.d) && this.w == xrb.v0(xrb.Sl, this.d)) {
            return;
        }
        g();
    }

    @Override
    public final void X(float f, int i) {
    }
}
