package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class p47 extends FrameLayout {
    public final oc0 a;
    public final af0 b;
    public final tra c;
    public final tra d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    public p47(Context context, final o47 o47Var, boolean z) {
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
        this.a = new oc0((rtb) null);
        af0 af0Var = new af0(getContext());
        this.b = af0Var;
        tra traVar = new tra(getContext());
        this.c = traVar;
        tra traVar2 = new tra(getContext());
        this.d = traVar2;
        af0Var.setRoundRadius(ol.M(23.0f));
        if (of6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(af0Var, sye.d(46, 46.0f, i, 12.0f, 8.0f, 12.0f, 0.0f));
        if (of6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        traVar.setGravity(i2);
        traVar.setMaxLines(1);
        uub.W(traVar, wtb.G6, null);
        traVar.setTextSize(17);
        traVar.setTypeface(ol.o());
        boolean z2 = of6.a0;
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
        addView(traVar, sye.d(-1, -2.0f, 48, f, 12.0f, f2, 0.0f));
        if (of6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        traVar2.setGravity(i3);
        traVar2.setMaxLines(1);
        uub.W(traVar2, wtb.y6, null);
        traVar2.setTextSize(14);
        boolean z3 = of6.a0;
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
        addView(traVar2, sye.d(-1, -2.0f, 48, f3, 36.0f, f4, 0.0f));
        int M2 = ol.M(17.0f);
        TextView textView = new TextView(getContext());
        textView.setBackground(ntb.f(wtb.Fi, 16.0f));
        if (of6.a0) {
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
        textView.setText(of6.M0(i5, null));
        uub.X(textView, wtb.Ji, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(ol.o());
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final p47 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                o47 o47Var2 = o47Var;
                p47 p47Var = this.b;
                switch (b) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = p47Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((b57) o47Var2).d(tL_chatInviteImporter, true);
                            return;
                        }
                        return;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = p47Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((b57) o47Var2).d(tL_chatInviteImporter2, false);
                            return;
                        }
                        return;
                }
            }
        });
        boolean z4 = of6.a0;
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
        addView(textView, sye.d(-2, 32.0f, i6, f5, 62.0f, f6, 0.0f));
        float measureText = textView.getPaint().measureText(textView.getText().toString()) + (M2 << 1);
        TextView textView2 = new TextView(getContext());
        int M3 = ol.M(16.0f);
        textView2.setBackground(wtb.i0(M3, M3, M3, M3, 0, wtb.w0(null, wtb.i6, false), -16777216));
        if (of6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView2.setGravity(i7 | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M2, 0, M2, 0);
        textView2.setText(of6.M0(2131751326, null));
        uub.X(textView2, wtb.n6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(ol.o());
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final p47 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                o47 o47Var2 = o47Var;
                p47 p47Var = this.b;
                switch (b) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = p47Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((b57) o47Var2).d(tL_chatInviteImporter, true);
                            return;
                        }
                        return;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = p47Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((b57) o47Var2).d(tL_chatInviteImporter2, false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, ol.M(32.0f), of6.a0 ? 5 : 3);
        layoutParams.topMargin = ol.M(62.0f);
        if (of6.a0) {
            M = 0;
        } else {
            M = (int) (ol.M(79.0f) + measureText);
        }
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = of6.a0 ? (int) (measureText + ol.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public af0 getAvatarImageView() {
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
            if (of6.a0) {
                M = 0.0f;
            } else {
                M = ol.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (of6.a0) {
                i = ol.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, wtb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(107.0f), 1073741824));
    }
}
