package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextUtils;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.ui.Components.Switch;
public final class lx8 extends FrameLayout {
    public final TextView a;
    public final TextView b;
    public final ImageView c;
    public final Switch d;
    public boolean e;
    public boolean f;
    public final f6c h;

    public lx8(Context context, f6c f6cVar) {
        super(context);
        int i;
        int i2;
        int i3;
        float f;
        float f2;
        int i4;
        int i5;
        float f3;
        float f4;
        this.h = f6cVar;
        ImageView imageView = new ImageView(context);
        this.c = imageView;
        imageView.setFocusable(false);
        imageView.setScaleType(ImageView.ScaleType.CENTER);
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(imageView, zdf.d(28, 28.0f, i | 48, 18.0f, 16.0f, 18.0f, 9.0f));
        TextView textView = new TextView(context);
        this.a = textView;
        m7c.X(textView, j6c.A6, f6cVar);
        wz8.x(textView, 1, 16.0f, 1, 1);
        textView.setSingleLine(true);
        if (on6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        textView.setGravity(i2 | 16);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        boolean z = on6.a0;
        if (z) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        int i6 = i3 | 48;
        if (z) {
            f = 66.0f;
        } else {
            f = 64.0f;
        }
        if (z) {
            f2 = 64.0f;
        } else {
            f2 = 66.0f;
        }
        addView(textView, zdf.d(-1, -2.0f, i6, f, 8.0f, f2, 0.0f));
        TextView textView2 = new TextView(context);
        this.b = textView2;
        m7c.X(textView2, j6c.t6, f6cVar);
        textView2.setTextSize(1, 13.0f);
        if (on6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView2.setGravity(i4);
        textView2.setLines(0);
        textView2.setMaxLines(0);
        textView2.setSingleLine(false);
        textView2.setEllipsize(null);
        textView2.setLineSpacing(cm.M(1.66f), 1.0f);
        boolean z2 = on6.a0;
        if (z2) {
            i5 = 5;
        } else {
            i5 = 3;
        }
        int i7 = i5 | 48;
        if (z2) {
            f3 = 66.0f;
        } else {
            f3 = 64.0f;
        }
        if (z2) {
            f4 = 64.0f;
        } else {
            f4 = 66.0f;
        }
        addView(textView2, zdf.d(-2, -2.0f, i7, f3, 31.0f, f4, 10.0f));
        Switch r3 = new Switch(context, f6cVar);
        this.d = r3;
        int i8 = j6c.G6;
        int i9 = j6c.H6;
        int i10 = j6c.X5;
        r3.d(i8, i9, i10, i10);
        addView(r3, zdf.d(37, 40.0f, (on6.a0 ? 3 : 5) | 48, 21.0f, 10.0f, 19.0f, 0.0f));
        r3.setFocusable(false);
    }

    public final void a(String str, String str2, tw5 tw5Var, int i, boolean z) {
        boolean o;
        this.a.setText(str);
        f6c f6cVar = this.h;
        if (f6cVar != null) {
            o = f6cVar.a();
        } else {
            o = j6c.I.o();
        }
        qh7 qh7Var = new qh7((byte) 1);
        qh7Var.b(tw5Var.a, tw5Var.b);
        qh7Var.b = o;
        ImageView imageView = this.c;
        imageView.setBackground(qh7Var);
        imageView.setImageResource(i);
        boolean z2 = this.e;
        Switch r0 = this.d;
        r0.b(0, z, z2);
        this.b.setText(str2);
        r0.setContentDescription(str);
    }

    @Override
    public final void dispatchDraw(Canvas canvas) {
        Paint paint;
        float M;
        int i;
        super.dispatchDraw(canvas);
        if (this.f) {
            f6c f6cVar = this.h;
            if (f6cVar != null) {
                paint = f6cVar.c("paintDivider");
            } else {
                paint = j6c.h0;
            }
            if (paint == null) {
                paint = j6c.h0;
            }
            Paint paint2 = paint;
            if (paint2 != null) {
                if (on6.a0) {
                    M = 0.0f;
                } else {
                    M = cm.M(19.0f);
                }
                float f = M;
                float measuredHeight = getMeasuredHeight() - 1;
                int measuredWidth = getMeasuredWidth();
                if (on6.a0) {
                    i = cm.M(19.0f);
                } else {
                    i = 0;
                }
                canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, paint2);
            }
        }
    }

    public Switch getCheckBox() {
        return this.d;
    }

    @Override
    public final void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        accessibilityNodeInfo.setClassName("android.widget.Switch");
        StringBuilder sb = new StringBuilder();
        sb.append(this.a.getText());
        TextView textView = this.b;
        if (textView != null && !TextUtils.isEmpty(textView.getText())) {
            sb.append("\n");
            sb.append(textView.getText());
        }
        accessibilityNodeInfo.setContentDescription(sb);
        accessibilityNodeInfo.setCheckable(true);
        accessibilityNodeInfo.setChecked(this.d.h);
    }

    public void setAnimationsEnabled(boolean z) {
        this.e = z;
    }

    public void setChecked(boolean z) {
        this.d.b(0, z, true);
    }

    public void setDivider(boolean z) {
        this.f = z;
        invalidate();
    }

    public void setValue(CharSequence charSequence) {
        this.b.setText(charSequence);
    }
}
