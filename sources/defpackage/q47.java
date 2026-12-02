package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class q47 extends FrameLayout {
    public final oc0 a;
    public final af0 b;
    public final ura c;
    public final ura d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    public q47(Context context, final p47 p47Var, boolean z) {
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
        this.a = new oc0((stb) null);
        af0 af0Var = new af0(getContext());
        this.b = af0Var;
        ura uraVar = new ura(getContext());
        this.c = uraVar;
        ura uraVar2 = new ura(getContext());
        this.d = uraVar2;
        af0Var.setRoundRadius(ol.M(23.0f));
        if (pf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(af0Var, tye.d(46, 46.0f, i, 12.0f, 8.0f, 12.0f, 0.0f));
        if (pf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        uraVar.setGravity(i2);
        uraVar.setMaxLines(1);
        vub.W(uraVar, xtb.G6, null);
        uraVar.setTextSize(17);
        uraVar.setTypeface(ol.o());
        boolean z2 = pf6.a0;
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
        addView(uraVar, tye.d(-1, -2.0f, 48, f, 12.0f, f2, 0.0f));
        if (pf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        uraVar2.setGravity(i3);
        uraVar2.setMaxLines(1);
        vub.W(uraVar2, xtb.y6, null);
        uraVar2.setTextSize(14);
        boolean z3 = pf6.a0;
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
        addView(uraVar2, tye.d(-1, -2.0f, 48, f3, 36.0f, f4, 0.0f));
        int M2 = ol.M(17.0f);
        TextView textView = new TextView(getContext());
        textView.setBackground(otb.f(xtb.Fi, 16.0f));
        if (pf6.a0) {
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
        textView.setText(pf6.M0(i5, null));
        vub.X(textView, xtb.Ji, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(ol.o());
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final q47 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                p47 p47Var2 = p47Var;
                q47 q47Var = this.b;
                switch (b) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = q47Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((c57) p47Var2).d(tL_chatInviteImporter, true);
                            return;
                        }
                        return;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = q47Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((c57) p47Var2).d(tL_chatInviteImporter2, false);
                            return;
                        }
                        return;
                }
            }
        });
        boolean z4 = pf6.a0;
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
        addView(textView, tye.d(-2, 32.0f, i6, f5, 62.0f, f6, 0.0f));
        float measureText = textView.getPaint().measureText(textView.getText().toString()) + (M2 << 1);
        TextView textView2 = new TextView(getContext());
        int M3 = ol.M(16.0f);
        textView2.setBackground(xtb.i0(M3, M3, M3, M3, 0, xtb.w0(null, xtb.i6, false), -16777216));
        if (pf6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView2.setGravity(i7 | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M2, 0, M2, 0);
        textView2.setText(pf6.M0(2131751326, null));
        vub.X(textView2, xtb.n6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(ol.o());
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final q47 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                p47 p47Var2 = p47Var;
                q47 q47Var = this.b;
                switch (b) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = q47Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((c57) p47Var2).d(tL_chatInviteImporter, true);
                            return;
                        }
                        return;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = q47Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((c57) p47Var2).d(tL_chatInviteImporter2, false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, ol.M(32.0f), pf6.a0 ? 5 : 3);
        layoutParams.topMargin = ol.M(62.0f);
        if (pf6.a0) {
            M = 0;
        } else {
            M = (int) (ol.M(79.0f) + measureText);
        }
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = pf6.a0 ? (int) (measureText + ol.M(79.0f)) : 0;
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
            if (pf6.a0) {
                M = 0.0f;
            } else {
                M = ol.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (pf6.a0) {
                i = ol.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, xtb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(ol.M(107.0f), 1073741824));
    }
}
