package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class qc7 extends FrameLayout {
    public final ld0 a;
    public final xf0 b;
    public final t3b c;
    public final t3b d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    public qc7(Context context, final pc7 pc7Var, boolean z) {
        super(context);
        int i;
        int i2;
        float f;
        float f2;
        int i3;
        float f3;
        float f4;
        int i4;
        int i5;
        int i6;
        float f5;
        float f6;
        int i7;
        int M;
        this.a = new ld0((f6c) null);
        xf0 xf0Var = new xf0(getContext());
        this.b = xf0Var;
        t3b t3bVar = new t3b(getContext());
        this.c = t3bVar;
        t3b t3bVar2 = new t3b(getContext());
        this.d = t3bVar2;
        xf0Var.setRoundRadius(cm.M(23.0f));
        if (on6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(xf0Var, zdf.d(46, 46.0f, i, 12.0f, 8.0f, 12.0f, 0.0f));
        if (on6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        t3bVar.setGravity(i2);
        t3bVar.setMaxLines(1);
        m7c.W(t3bVar, j6c.A6, null);
        t3bVar.setTextSize(17);
        t3bVar.setTypeface(cm.o());
        boolean z2 = on6.a0;
        if (z2) {
            f = 12.0f;
        } else {
            f = 74.0f;
        }
        if (z2) {
            f2 = 74.0f;
        } else {
            f2 = 12.0f;
        }
        addView(t3bVar, zdf.d(-1, -2.0f, 48, f, 12.0f, f2, 0.0f));
        if (on6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        t3bVar2.setGravity(i3);
        t3bVar2.setMaxLines(1);
        m7c.W(t3bVar2, j6c.s6, null);
        t3bVar2.setTextSize(14);
        boolean z3 = on6.a0;
        if (z3) {
            f3 = 12.0f;
        } else {
            f3 = 74.0f;
        }
        if (z3) {
            f4 = 74.0f;
        } else {
            f4 = 12.0f;
        }
        addView(t3bVar2, zdf.d(-1, -2.0f, 48, f3, 36.0f, f4, 0.0f));
        int M2 = cm.M(17.0f);
        TextView textView = new TextView(getContext());
        textView.setBackground(b6c.f(j6c.xi, 16.0f));
        if (on6.a0) {
            i4 = 5;
        } else {
            i4 = 3;
        }
        textView.setGravity(i4 | 16);
        textView.setMaxLines(1);
        textView.setPadding(M2, 0, M2, 0);
        if (z) {
            i5 = 2131754371;
        } else {
            i5 = 2131754366;
        }
        textView.setText(on6.M0(i5, null));
        m7c.X(textView, j6c.Bi, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(cm.o());
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final qc7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                pc7 pc7Var2 = pc7Var;
                qc7 qc7Var = this.b;
                switch (b) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = qc7Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((cd7) pc7Var2).d(tL_chatInviteImporter, true);
                            return;
                        }
                        return;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = qc7Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((cd7) pc7Var2).d(tL_chatInviteImporter2, false);
                            return;
                        }
                        return;
                }
            }
        });
        boolean z4 = on6.a0;
        if (z4) {
            i6 = 5;
            f5 = 0.0f;
        } else {
            i6 = 3;
            f5 = 73.0f;
        }
        if (z4) {
            f6 = 73.0f;
        } else {
            f6 = 0.0f;
        }
        addView(textView, zdf.d(-2, 32.0f, i6, f5, 62.0f, f6, 0.0f));
        float measureText = textView.getPaint().measureText(textView.getText().toString()) + (M2 << 1);
        TextView textView2 = new TextView(getContext());
        int M3 = cm.M(16.0f);
        textView2.setBackground(j6c.g0(M3, M3, M3, M3, 0, j6c.v0(null, j6c.c6, false), -16777216));
        if (on6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView2.setGravity(i7 | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M2, 0, M2, 0);
        textView2.setText(on6.M0(2131751328, null));
        m7c.X(textView2, j6c.h6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(cm.o());
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final qc7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                pc7 pc7Var2 = pc7Var;
                qc7 qc7Var = this.b;
                switch (b) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = qc7Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((cd7) pc7Var2).d(tL_chatInviteImporter, true);
                            return;
                        }
                        return;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = qc7Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((cd7) pc7Var2).d(tL_chatInviteImporter2, false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, cm.M(32.0f), on6.a0 ? 5 : 3);
        layoutParams.topMargin = cm.M(62.0f);
        if (on6.a0) {
            M = 0;
        } else {
            M = (int) (cm.M(79.0f) + measureText);
        }
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = on6.a0 ? (int) (measureText + cm.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public xf0 getAvatarImageView() {
        return this.b;
    }

    public TLRPC.TL_chatInviteImporter getImporter() {
        return this.e;
    }

    public String getStatus() {
        return this.d.getText().toString();
    }

    @Override
    public final void onDraw(Canvas canvas) {
        float M;
        int i;
        super.onDraw(canvas);
        if (this.f) {
            if (on6.a0) {
                M = 0.0f;
            } else {
                M = cm.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (on6.a0) {
                i = cm.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, j6c.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(cm.M(107.0f), 1073741824));
    }
}
