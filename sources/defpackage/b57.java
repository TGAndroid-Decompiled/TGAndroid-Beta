package defpackage;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
public final class b57 extends FrameLayout {
    public final pc0 a;
    public final bf0 b;
    public final gta c;
    public final gta d;
    public TLRPC.TL_chatInviteImporter e;
    public boolean f;

    public b57(Context context, final a57 a57Var, boolean z) {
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
        this.a = new pc0((hvb) null);
        bf0 bf0Var = new bf0(getContext());
        this.b = bf0Var;
        gta gtaVar = new gta(getContext());
        this.c = gtaVar;
        gta gtaVar2 = new gta(getContext());
        this.d = gtaVar2;
        bf0Var.setRoundRadius(pl.M(23.0f));
        if (ag6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        addView(bf0Var, j0f.d(46, 46.0f, i, 12.0f, 8.0f, 12.0f, 0.0f));
        if (ag6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        gtaVar.setGravity(i2);
        gtaVar.setMaxLines(1);
        jwb.W(gtaVar, lvb.G6, null);
        gtaVar.setTextSize(17);
        gtaVar.setTypeface(pl.o());
        boolean z2 = ag6.a0;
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
        addView(gtaVar, j0f.d(-1, -2.0f, 48, f, 12.0f, f2, 0.0f));
        if (ag6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        gtaVar2.setGravity(i3);
        gtaVar2.setMaxLines(1);
        jwb.W(gtaVar2, lvb.y6, null);
        gtaVar2.setTextSize(14);
        boolean z3 = ag6.a0;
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
        addView(gtaVar2, j0f.d(-1, -2.0f, 48, f3, 36.0f, f4, 0.0f));
        int M2 = pl.M(17.0f);
        TextView textView = new TextView(getContext());
        textView.setBackground(dvb.f(lvb.Fi, 16.0f));
        if (ag6.a0) {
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
        textView.setText(ag6.M0(i5, null));
        jwb.X(textView, lvb.Ji, null);
        textView.setTextSize(14.0f);
        textView.setTypeface(pl.o());
        textView.setOnClickListener(new View.OnClickListener(this) {
            public final b57 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                a57 a57Var2 = a57Var;
                b57 b57Var = this.b;
                switch (b) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = b57Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((n57) a57Var2).d(tL_chatInviteImporter, true);
                            return;
                        }
                        return;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = b57Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((n57) a57Var2).d(tL_chatInviteImporter2, false);
                            return;
                        }
                        return;
                }
            }
        });
        boolean z4 = ag6.a0;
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
        addView(textView, j0f.d(-2, 32.0f, i6, f5, 62.0f, f6, 0.0f));
        float measureText = textView.getPaint().measureText(textView.getText().toString()) + (M2 << 1);
        TextView textView2 = new TextView(getContext());
        int M3 = pl.M(16.0f);
        textView2.setBackground(lvb.i0(M3, M3, M3, M3, 0, lvb.w0(null, lvb.i6, false), -16777216));
        if (ag6.a0) {
            i7 = 5;
        } else {
            i7 = 3;
        }
        textView2.setGravity(i7 | 16);
        textView2.setMaxLines(1);
        textView2.setPadding(M2, 0, M2, 0);
        textView2.setText(ag6.M0(2131751326, null));
        jwb.X(textView2, lvb.n6, null);
        textView2.setTextSize(14.0f);
        textView2.setTypeface(pl.o());
        textView2.setOnClickListener(new View.OnClickListener(this) {
            public final b57 b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r3;
                a57 a57Var2 = a57Var;
                b57 b57Var = this.b;
                switch (b) {
                    case 0:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter = b57Var.e;
                        if (tL_chatInviteImporter != null) {
                            ((n57) a57Var2).d(tL_chatInviteImporter, true);
                            return;
                        }
                        return;
                    default:
                        TLRPC.TL_chatInviteImporter tL_chatInviteImporter2 = b57Var.e;
                        if (tL_chatInviteImporter2 != null) {
                            ((n57) a57Var2).d(tL_chatInviteImporter2, false);
                            return;
                        }
                        return;
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, pl.M(32.0f), ag6.a0 ? 5 : 3);
        layoutParams.topMargin = pl.M(62.0f);
        if (ag6.a0) {
            M = 0;
        } else {
            M = (int) (pl.M(79.0f) + measureText);
        }
        layoutParams.leftMargin = M;
        layoutParams.rightMargin = ag6.a0 ? (int) (measureText + pl.M(79.0f)) : 0;
        addView(textView2, layoutParams);
    }

    public bf0 getAvatarImageView() {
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
            if (ag6.a0) {
                M = 0.0f;
            } else {
                M = pl.M(72.0f);
            }
            float f = M;
            float measuredHeight = getMeasuredHeight() - 1;
            int measuredWidth = getMeasuredWidth();
            if (ag6.a0) {
                i = pl.M(72.0f);
            } else {
                i = 0;
            }
            canvas.drawLine(f, measuredHeight, measuredWidth - i, getMeasuredHeight() - 1, lvb.j0);
        }
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(View.MeasureSpec.getSize(i), 1073741824), View.MeasureSpec.makeMeasureSpec(pl.M(107.0f), 1073741824));
    }
}
