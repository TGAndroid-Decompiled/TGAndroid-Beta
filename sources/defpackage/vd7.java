package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class vd7 extends FrameLayout {
    public final je0 a;
    public final vg0 b;
    public final i5b c;
    public final i5b d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    public vd7(Context context, final ud7 ud7Var, boolean z) {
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
        this.a = new je0((krd) null);
        vg0 vg0Var = new vg0(getContext());
        this.b = vg0Var;
        i5b i5bVar = new i5b(getContext());
        this.c = i5bVar;
        i5b i5bVar2 = new i5b(getContext());
        this.d = i5bVar2;
        vg0Var.setRoundRadius(an.M(23.0f));
        if (qo6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(vg0Var, tzg.d(46, 46.0f, i, 12.0f, 8.0f, 12.0f, 0.0f));
        if (qo6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        i5bVar.setGravity(i2);
        i5bVar.setMaxLines(1);
        qsd.W(i5bVar, ord.A6, null);
        i5bVar.setTextSize(17);
        i5bVar.setTypeface(an.o());
        boolean z2 = qo6.a0;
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
        addView(i5bVar, tzg.d(-1, -2.0f, 48, f, 12.0f, f2, 0.0f));
        if (qo6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        i5bVar2.setGravity(i3);
        i5bVar2.setMaxLines(1);
        qsd.W(i5bVar2, ord.s6, null);
        i5bVar2.setTextSize(14);
        boolean z3 = qo6.a0;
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
        addView(i5bVar2, tzg.d(-1, -2.0f, 48, f3, 36.0f, f4, 0.0f));
        int M2 = an.M(17.0f);
        TextView textView = new TextView(getContext());
        textView.setBackground(grd.f(ord.xi, 16.0f));
        if (qo6.a0) {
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
        textView.setText(qo6.M0(i5, null));
        qsd.X(textView, ord.Bi, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(an.o());
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final vd7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                ud7 ud7Var2 = ud7Var;
                vd7 vd7Var = this.b;
                switch (b) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = vd7Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((ie7) ud7Var2).d(tL_chatInviteImporter, true);
                            return;
                        }
                        return;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = vd7Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((ie7) ud7Var2).d(tL_chatInviteImporter2, false);
                            return;
                        }
                        return;
                }
            }
        });
        boolean z4 = qo6.a0;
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
        addView(textView, tzg.d(-2, 32.0f, i6, f5, 62.0f, f6, 0.0f));
        float e = g19.e(textView, textView.getPaint()) + (M2 << 1);
        TextView textView2 = new TextView(getContext());
        int M3 = an.M(16.0f);
        textView2.setBackground(ord.h0(M3, M3, M3, M3, 0, ord.v0(null, ord.c6, false), -16777216));
        if (qo6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView2.setGravity(i7 | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M2, 0, M2, 0);
        textView2.setText(qo6.M0(2131751292, null));
        qsd.X(textView2, ord.h6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(an.o());
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final vd7 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                ud7 ud7Var2 = ud7Var;
                vd7 vd7Var = this.b;
                switch (b) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = vd7Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((ie7) ud7Var2).d(tL_chatInviteImporter, true);
                            return;
                        }
                        return;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = vd7Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((ie7) ud7Var2).d(tL_chatInviteImporter2, false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, an.M(32.0f), qo6.a0 ? 5 : 3);
        layoutParams.topMargin = an.M(62.0f);
        if (qo6.a0) {
            M = 0;
        } else {
            M = (int) (an.M(79.0f) + e);
        }
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = qo6.a0 ? (int) (e + an.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public vg0 getAvatarImageView() {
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
            if (qo6.a0) {
                M = 0.0f;
            } else {
                M = an.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (qo6.a0) {
                i = an.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, ord.h0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(an.M(107.0f), 1073741824));
    }
}
