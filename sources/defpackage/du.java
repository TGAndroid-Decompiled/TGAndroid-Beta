package defpackage;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.text.Layout;
import android.util.Property;
import android.view.MotionEvent;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import java.util.ArrayList;
import java.util.HashSet;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.o;
public final class du extends FrameLayout implements frb, xsb {
    public AnimatorSet E;
    public final boolean F;
    public TL_iv.pageBlockChannel G;
    public int a;
    public final xl5 b;
    public final cx c;
    public final ay2 d;
    public final TextView e;
    public final ImageView f;
    public byte h;
    public aw n;
    public int r;
    public final int s;
    public final int w;
    public int x;
    public final Paint y;

    public du(Context context, xl5 xl5Var, cx cxVar, int i) {
        super(context);
        this.s = gl.M(18.0f);
        this.w = gl.M(11.0f);
        this.b = xl5Var;
        this.c = cxVar;
        setWillNotDraw(false);
        this.y = new Paint();
        this.F = i;
        TextView textView = new TextView(context);
        this.e = textView;
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(gl.o());
        textView.setText(ue6.M0(2131752361, null));
        textView.setGravity(19);
        addView(textView, vxe.e(-2, 39, 53));
        textView.setOnClickListener(new t(this, xl5Var, (byte) 18));
        ImageView imageView = new ImageView(context);
        this.f = imageView;
        imageView.setImageResource(2131231629);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        addView(imageView, vxe.e(39, 39, 53));
        ay2 ay2Var = new ay2(context, 0);
        this.d = ay2Var;
        addView(ay2Var, vxe.e(39, 39, 53));
    }

    public final void a(int i, boolean z) {
        float f;
        float f2;
        float f3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        float f12;
        float f13;
        float f14;
        float f15;
        float f16;
        float f17;
        float f18;
        AnimatorSet animatorSet = this.E;
        if (animatorSet != null) {
            animatorSet.cancel();
        }
        this.h = i;
        ImageView imageView = this.f;
        ay2 ay2Var = this.d;
        TextView textView = this.e;
        if (z) {
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.E = animatorSet2;
            if (i == 0) {
                f10 = 1.0f;
            } else {
                f10 = 0.0f;
            }
            float[] fArr = {f10};
            Property property = View.ALPHA;
            ObjectAnimator ofFloat = ObjectAnimator.ofFloat(textView, property, fArr);
            if (i == 0) {
                f11 = 1.0f;
            } else {
                f11 = 0.1f;
            }
            float[] fArr2 = {f11};
            Property property2 = View.SCALE_X;
            ObjectAnimator ofFloat2 = ObjectAnimator.ofFloat(textView, property2, fArr2);
            if (i == 0) {
                f12 = 1.0f;
            } else {
                f12 = 0.1f;
            }
            Property property3 = View.SCALE_Y;
            ObjectAnimator ofFloat3 = ObjectAnimator.ofFloat(textView, property3, f12);
            if (i == 1) {
                f13 = 1.0f;
            } else {
                f13 = 0.0f;
            }
            ObjectAnimator ofFloat4 = ObjectAnimator.ofFloat(ay2Var, property, f13);
            if (i == 1) {
                f14 = 1.0f;
            } else {
                f14 = 0.1f;
            }
            ObjectAnimator ofFloat5 = ObjectAnimator.ofFloat(ay2Var, property2, f14);
            if (i == 1) {
                f15 = 1.0f;
            } else {
                f15 = 0.1f;
            }
            ObjectAnimator ofFloat6 = ObjectAnimator.ofFloat(ay2Var, property3, f15);
            if (i == 2) {
                f16 = 1.0f;
            } else {
                f16 = 0.0f;
            }
            ObjectAnimator ofFloat7 = ObjectAnimator.ofFloat(imageView, property, f16);
            if (i == 2) {
                f17 = 1.0f;
            } else {
                f17 = 0.1f;
            }
            ObjectAnimator ofFloat8 = ObjectAnimator.ofFloat(imageView, property2, f17);
            if (i == 2) {
                f18 = 1.0f;
            } else {
                f18 = 0.1f;
            }
            animatorSet2.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4, ofFloat5, ofFloat6, ofFloat7, ofFloat8, ObjectAnimator.ofFloat(imageView, property3, f18));
            this.E.setDuration(150L);
            this.E.start();
            return;
        }
        if (i == 0) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        textView.setAlpha(f);
        if (i == 0) {
            f2 = 1.0f;
        } else {
            f2 = 0.1f;
        }
        textView.setScaleX(f2);
        if (i == 0) {
            f3 = 1.0f;
        } else {
            f3 = 0.1f;
        }
        textView.setScaleY(f3);
        if (i == 1) {
            f4 = 1.0f;
        } else {
            f4 = 0.0f;
        }
        ay2Var.setAlpha(f4);
        if (i == 1) {
            f5 = 1.0f;
        } else {
            f5 = 0.1f;
        }
        ay2Var.setScaleX(f5);
        if (i == 1) {
            f6 = 1.0f;
        } else {
            f6 = 0.1f;
        }
        ay2Var.setScaleY(f6);
        if (i == 2) {
            f7 = 1.0f;
        } else {
            f7 = 0.0f;
        }
        imageView.setAlpha(f7);
        if (i == 2) {
            f8 = 1.0f;
        } else {
            f8 = 0.1f;
        }
        imageView.setScaleX(f8);
        if (i == 2) {
            f9 = 1.0f;
        } else {
            f9 = 0.1f;
        }
        imageView.setScaleY(f9);
    }

    @Override
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.M6));
        hashSet.add(Integer.valueOf(etb.J6));
        hashSet.add(Integer.valueOf(etb.y6));
    }

    @Override
    public final void k(ArrayList arrayList) {
        aw awVar = this.n;
        if (awVar != null) {
            arrayList.add(awVar);
        }
    }

    @Override
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        aw awVar = this.n;
        if (awVar != null) {
            awVar.k(this);
        }
    }

    @Override
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        aw awVar = this.n;
        if (awVar != null) {
            awVar.h(this);
        }
    }

    @Override
    public final void onDraw(Canvas canvas) {
        if (this.G != null) {
            canvas.drawRect(0.0f, 0.0f, getMeasuredWidth(), gl.M(39.0f), this.y);
            aw awVar = this.n;
            if (awVar != null && awVar.d.getLineCount() > 0) {
                canvas.save();
                int i = this.w;
                int i2 = this.s;
                cx cxVar = this.c;
                if (cxVar != null && cxVar.H) {
                    canvas.translate((getMeasuredWidth() - this.n.d.getLineWidth(0)) - i2, i);
                } else {
                    canvas.translate(i2, i);
                }
                if (!this.F) {
                    o.s(this.b, canvas, this, 0);
                }
                this.n.d(canvas, this);
                canvas.restore();
            }
        }
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setEnabled(true);
        aw awVar = this.n;
        if (awVar == null) {
            return;
        }
        accessibilityNodeInfo.setText(o.f(2131754900, o.g(this.b, this.c, awVar)));
    }

    @Override
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int M = ((this.r / 2) + this.x) - gl.M(19.0f);
        int i5 = this.x;
        int M2 = gl.M(20.0f);
        int M3 = gl.M(39.0f);
        this.f.layout(M, 0, M2 + (this.r / 2) + i5, M3);
        this.d.layout(((this.r / 2) + this.x) - gl.M(19.0f), 0, gl.M(20.0f) + (this.r / 2) + this.x, gl.M(39.0f));
        int i6 = this.x;
        TextView textView = this.e;
        textView.layout(i6, 0, textView.getMeasuredWidth() + i6, textView.getMeasuredHeight());
    }

    @Override
    public final void onMeasure(int i, int i2) {
        Layout.Alignment alignment;
        int size = View.MeasureSpec.getSize(i);
        setMeasuredDimension(size, gl.M(48.0f));
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), Integer.MIN_VALUE);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(gl.M(39.0f), 1073741824);
        TextView textView = this.e;
        textView.measure(makeMeasureSpec, makeMeasureSpec2);
        this.r = textView.getMeasuredWidth();
        this.d.measure(View.MeasureSpec.makeMeasureSpec(gl.M(39.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(39.0f), 1073741824));
        this.f.measure(View.MeasureSpec.makeMeasureSpec(gl.M(39.0f), 1073741824), View.MeasureSpec.makeMeasureSpec(gl.M(39.0f), 1073741824));
        TL_iv.pageBlockChannel pageblockchannel = this.G;
        if (pageblockchannel != null) {
            String str = pageblockchannel.channel.title;
            int M = (size - gl.M(52.0f)) - this.r;
            TL_iv.pageBlockChannel pageblockchannel2 = this.G;
            Layout.Alignment[] alignmentArr = n5b.a;
            if (alignmentArr.length >= 5) {
                alignment = alignmentArr[3];
            } else {
                alignment = Layout.Alignment.ALIGN_NORMAL;
            }
            Layout.Alignment alignment2 = alignment;
            this.n = o.n(this.b, this, str, null, M, this.w, pageblockchannel2, alignment2, 1, this.c);
            int i3 = this.s;
            cx cxVar = this.c;
            if (cxVar != null && cxVar.H) {
                this.x = i3;
            } else {
                this.x = (getMeasuredWidth() - i3) - this.r;
            }
            aw awVar = this.n;
            if (awVar != null) {
                awVar.s = i3;
                awVar.w = this.w;
            }
        }
    }

    @Override
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.F) {
            return super.onTouchEvent(motionEvent);
        }
        if (!o.i(this.b, this.c, motionEvent, this, this.n, this.s, this.w) && !super.onTouchEvent(motionEvent)) {
            return false;
        }
        return true;
    }

    public void setBlock(TL_iv.pageBlockChannel pageblockchannel) {
        du duVar;
        this.G = pageblockchannel;
        boolean z = this.F;
        ImageView imageView = this.f;
        Paint paint = this.y;
        TextView textView = this.e;
        xl5 xl5Var = this.b;
        if (!z) {
            int i = etb.M6;
            o oVar = (o) xl5Var;
            oVar.getClass();
            int w0 = etb.w0(null, i, false);
            int red = Color.red(w0);
            int green = Color.green(w0);
            int blue = Color.blue(w0);
            oVar.getClass();
            textView.setTextColor(etb.w0(null, etb.J6, false));
            paint.setColor(Color.argb(34, red, green, blue));
            oVar.getClass();
            this.a = etb.w0(null, etb.y6, false);
            imageView.setColorFilter(new PorterDuffColorFilter(this.a, PorterDuff.Mode.MULTIPLY));
        } else {
            textView.setTextColor(-1);
            paint.setColor(2130706432);
            imageView.setColorFilter(new PorterDuffColorFilter(-1, PorterDuff.Mode.MULTIPLY));
        }
        TLRPC.Chat M0 = fg7.s1(((o) xl5Var).Y).M0(Long.valueOf(pageblockchannel.channel.id));
        if (M0 != null && !M0.min) {
            xl5Var.n = M0;
            if (M0.left && !M0.kicked) {
                a(0, false);
            } else {
                a(4, false);
            }
            duVar = this;
        } else {
            TLRPC.Chat chat = pageblockchannel.channel;
            if (!xl5Var.r && ae2.t0(chat)) {
                xl5Var.r = true;
                int i2 = ((o) xl5Var).Y;
                TLRPC.TL_contacts_resolveUsername tL_contacts_resolveUsername = new TLRPC.TL_contacts_resolveUsername();
                tL_contacts_resolveUsername.username = chat.username;
                duVar = this;
                ConnectionsManager.getInstance(i2).sendRequest(tL_contacts_resolveUsername, new kh(xl5Var, this.c, i2, duVar, (byte) 1));
            } else {
                duVar = this;
            }
            duVar.a(1, false);
        }
        duVar.requestLayout();
    }

    @Override
    public final void updateColors() {
        TextView textView;
        ImageView imageView;
        Paint paint;
        try {
            if (!this.F && this.G != null && this.b != null && (textView = this.e) != null && (imageView = this.f) != null && (paint = this.y) != null) {
                int w0 = etb.w0(null, etb.M6, false);
                textView.setTextColor(etb.w0(null, etb.J6, false));
                paint.setColor(Color.argb(34, Color.red(w0), Color.green(w0), Color.blue(w0)));
                int w02 = etb.w0(null, etb.y6, false);
                if (w02 != this.a) {
                    this.a = w02;
                    imageView.setColorFilter(new PorterDuffColorFilter(w02, PorterDuff.Mode.MULTIPLY));
                }
                invalidate();
            }
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }
}
