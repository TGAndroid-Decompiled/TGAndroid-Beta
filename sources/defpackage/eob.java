package defpackage;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.text.TextUtils;
import android.widget.FrameLayout;
import android.widget.TableRow;
import android.widget.TextView;
public final class eob extends FrameLayout {
    public final TableRow E;
    public final TextView a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final af0 f;
    public final af0 h;
    public final stb n;
    public final Paint r;
    private final Path s;
    public final RectF w;
    public final FrameLayout x;
    public final FrameLayout y;

    public eob(Context context, stb stbVar) {
        super(context);
        float f;
        int i;
        float f2;
        int i2;
        float f3;
        float f4;
        float f5;
        float f6;
        int i3;
        float f7;
        float f8;
        float f9;
        float f10;
        boolean z;
        Paint paint = new Paint();
        this.r = paint;
        this.s = new Path();
        this.w = new RectF();
        paint.setStyle(Paint.Style.STROKE);
        this.n = stbVar;
        TextView b = b(pf6.M0(2131753508, null), false);
        TextView b2 = b(pf6.M0(2131753164, null), false);
        TextView b3 = b(pf6.M0(2131753486, null), false);
        TextView b4 = b(pf6.M0(2131753307, null), false);
        TextView b5 = b(pf6.M0(2131753525, null), false);
        TextView b6 = b(null, true);
        this.a = b6;
        TextView b7 = b(null, true);
        this.b = b7;
        TextView b8 = b(null, false);
        this.c = b8;
        TextView b9 = b(null, true);
        this.d = b9;
        TextView b10 = b(null, false);
        this.e = b10;
        af0 af0Var = new af0(context);
        this.f = af0Var;
        af0Var.setRoundRadius(ol.M(12.0f));
        af0 af0Var2 = new af0(context);
        this.h = af0Var2;
        af0Var2.setRoundRadius(ol.M(12.0f));
        TableRow tableRow = new TableRow(context);
        FrameLayout frameLayout = new FrameLayout(context);
        this.x = frameLayout;
        boolean z2 = pf6.a0;
        if (z2) {
            i = 5;
            f = 0.0f;
        } else {
            f = 12.0f;
            i = 3;
        }
        if (z2) {
            f2 = 12.0f;
        } else {
            f2 = 0.0f;
        }
        frameLayout.addView(af0Var, tye.d(24, 24.0f, i, f, 0.0f, f2, 0.0f));
        boolean z3 = pf6.a0;
        if (z3) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        int i4 = i2 | 16;
        if (z3) {
            f3 = 0.0f;
        } else {
            f3 = 29.0f;
        }
        if (z3) {
            f4 = 29.0f;
        } else {
            f4 = 0.0f;
        }
        frameLayout.addView(b6, tye.d(-2, -2.0f, i4, f3, 0.0f, f4, 0.0f));
        if (pf6.a0) {
            f5 = 1.0f;
        } else {
            f5 = 0.0f;
        }
        TableRow.LayoutParams layoutParams = new TableRow.LayoutParams(-2, -2, f5);
        layoutParams.gravity = 16;
        if (pf6.a0) {
            tableRow.addView(frameLayout, layoutParams);
            tableRow.addView(b, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow.addView(b, new TableRow.LayoutParams(-2, -2));
            tableRow.addView(frameLayout, layoutParams);
        }
        frameLayout.setPadding(0, ol.M(6.0f), 0, ol.M(6.0f));
        TableRow tableRow2 = new TableRow(context);
        FrameLayout frameLayout2 = new FrameLayout(context);
        this.y = frameLayout2;
        boolean z4 = pf6.a0;
        if (z4) {
            i3 = 5;
            f6 = 0.0f;
        } else {
            f6 = 12.0f;
            i3 = 3;
        }
        if (z4) {
            f7 = 12.0f;
        } else {
            f7 = 0.0f;
        }
        frameLayout2.addView(af0Var2, tye.d(24, 24.0f, i3, f6, 0.0f, f7, 0.0f));
        boolean z5 = pf6.a0;
        int i5 = (z5 ? 5 : 3) | 16;
        if (z5) {
            f8 = 0.0f;
        } else {
            f8 = 29.0f;
        }
        if (z5) {
            f9 = 29.0f;
        } else {
            f9 = 0.0f;
        }
        frameLayout2.addView(b7, tye.d(-2, -2.0f, i5, f8, 0.0f, f9, 0.0f));
        if (pf6.a0) {
            f10 = 1.0f;
        } else {
            f10 = 0.0f;
        }
        TableRow.LayoutParams layoutParams2 = new TableRow.LayoutParams(-2, -2, f10);
        layoutParams2.gravity = 16;
        if (pf6.a0) {
            tableRow2.addView(frameLayout2, layoutParams2);
            tableRow2.addView(b2, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow2.addView(b2, new TableRow.LayoutParams(-2, -2));
            tableRow2.addView(frameLayout2, layoutParams2);
        }
        frameLayout2.setPadding(0, ol.M(6.0f), 0, ol.M(6.0f));
        TableRow tableRow3 = new TableRow(context);
        if (pf6.a0) {
            tableRow3.addView(b8, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow3.addView(b3, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow3.addView(b3, new TableRow.LayoutParams(-2, -2));
            tableRow3.addView(b8, new TableRow.LayoutParams(-2, -2));
        }
        TableRow tableRow4 = new TableRow(context);
        this.E = tableRow4;
        if (pf6.a0) {
            tableRow4.addView(b9, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow4.addView(b4, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow4.addView(b4, new TableRow.LayoutParams(-2, -2));
            tableRow4.addView(b9, new TableRow.LayoutParams(-2, -2));
        }
        TableRow tableRow5 = new TableRow(context);
        if (pf6.a0) {
            tableRow5.addView(b10, new TableRow.LayoutParams(-2, -2, 1.0f));
            tableRow5.addView(b5, new TableRow.LayoutParams(-2, -2));
        } else {
            tableRow5.addView(b5, new TableRow.LayoutParams(-2, -2));
            tableRow5.addView(b10, new TableRow.LayoutParams(-2, -2));
        }
        cob cobVar = new cob(this, context, stbVar);
        cobVar.addView(tableRow);
        cobVar.addView(tableRow2);
        cobVar.addView(tableRow3);
        cobVar.addView(tableRow4);
        cobVar.addView(tableRow5);
        if (pf6.a0) {
            z = true;
            cobVar.setColumnShrinkable(0, true);
        } else {
            z = true;
            cobVar.setColumnShrinkable(1, true);
        }
        addView(cobVar, tye.c(-2.0f, -1));
        cobVar.setOutlineProvider(new fj((byte) 18));
        cobVar.setClipToOutline(z);
        setPaddingRelative(ol.M(14.0f), ol.M(18.0f), ol.M(14.0f), 0);
    }

    public final TextView b(String str, boolean z) {
        TextView textView;
        int i;
        float f;
        int i2;
        stb stbVar = this.n;
        if (z) {
            textView = new na6(getContext(), stbVar);
            vub.G(textView, xtb.J6, stbVar);
            i = xtb.m5;
        } else {
            textView = new TextView(getContext());
            i = xtb.j5;
        }
        vub.X(textView, i, stbVar);
        textView.setTextSize(1, 14.0f);
        if (!z) {
            if (pf6.a0) {
                i2 = 5;
            } else {
                i2 = 3;
            }
            textView.setGravity(i2);
        }
        if (str != null) {
            textView.setTypeface(ol.o());
            textView.setText(str);
            vub.h(xtb.e7, stbVar, textView);
            float f2 = 12.0f;
            if (pf6.a0) {
                f = 32.0f;
            } else {
                f = 12.0f;
            }
            int M = ol.M(f);
            int M2 = ol.M(11.0f);
            if (!pf6.a0) {
                f2 = 32.0f;
            }
            textView.setPadding(M, M2, ol.M(f2), ol.M(11.0f));
            return textView;
        }
        textView.setSingleLine(true);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setPadding(ol.M(14.0f), 0, ol.M(14.0f), 0);
        return textView;
    }
}
