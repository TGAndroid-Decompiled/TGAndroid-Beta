package defpackage;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class pe5 extends ph5 {
    public final ue5 n1;

    public pe5(ue5 ue5Var, Context context, TLRPC.Chat chat, boolean z) {
        super(context, false);
        int i;
        int i2;
        int i3;
        this.n1 = ue5Var;
        int i4 = vxb.Og;
        int v0 = vxb.v0(null, i4, false);
        xyb.x(this.b, this.q0, i4, null, PorterDuff.Mode.MULTIPLY);
        lh5 lh5Var = new lh5(this, context);
        this.b = lh5Var;
        lh5Var.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setBackgroundDrawable(this.q0);
        ViewGroup viewGroup = this.b;
        int i5 = this.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        TextView textView = new TextView(getContext());
        if (bf2.W(chat)) {
            textView.setText(fi6.M0(2131743020, null));
        } else {
            textView.setText(fi6.M0(2131742802, null));
        }
        textView.setTextColor(-1);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        if (fi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        ViewGroup viewGroup2 = this.b;
        if (fi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        viewGroup2.addView(textView, x2f.d(-2, -2.0f, i2 | 48, 24.0f, 29.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(getContext());
        textView2.setText(fi6.M0(2131742801, null));
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 14.0f);
        if (fi6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 48);
        this.b.addView(textView2, x2f.d(-2, -2.0f, (fi6.a0 ? 5 : 3) | 48, 24.0f, 62.0f, 24.0f, 0.0f));
        this.k1 = new TextView[3];
        fsc fscVar = new fsc(context);
        this.h1 = fscVar;
        fscVar.setClipChildren(false);
        fscVar.setOffscreenPageLimit(4);
        fscVar.setClipToPadding(false);
        bm.z3(fscVar, 2130706432);
        fscVar.setAdapter(new oh5(this, (byte) 0));
        fscVar.setPageMargin(0);
        this.b.addView(fscVar, x2f.d(-1, -1.0f, 1, 0.0f, 100.0f, 0.0f, 130.0f));
        fscVar.b(new mh5(this));
        View view = new View(getContext());
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        view.setBackground(new GradientDrawable(orientation, new int[]{v0, 0}));
        this.b.addView(view, x2f.d(120, -1.0f, 51, 0.0f, 100.0f, 0.0f, 130.0f));
        View view2 = new View(getContext());
        view2.setBackground(new GradientDrawable(orientation, new int[]{0, v0}));
        this.b.addView(view2, x2f.d(120, -1.0f, 53, 0.0f, 100.0f, 0.0f, 130.0f));
        nh5 nh5Var = new nh5(this, getContext());
        this.i1 = nh5Var;
        nh5Var.setMinWidth(bm.M(64.0f));
        nh5Var.setTag(-1);
        nh5Var.setTextSize(1, 14.0f);
        int i6 = vxb.Wg;
        xyb.X(nh5Var, i6, null);
        nh5Var.setGravity(17);
        nh5Var.setTypeface(bm.o());
        nh5Var.setText(fi6.M0(2131742803, null));
        int M = bm.M(6.0f);
        int o = hp2.o(vxb.v0(null, i6, false), 76);
        nh5Var.setForeground(vxb.g0(M, M, M, M, 0, o, o));
        nh5Var.setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
        nh5Var.setOnClickListener(new og5(this, (byte) 3));
        this.b.addView(nh5Var, x2f.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.j1 = linearLayout;
        this.b.addView(linearLayout, x2f.e(-2, 64, 80));
        int i7 = 0;
        while (true) {
            TextView[] textViewArr = this.k1;
            if (i7 >= textViewArr.length) {
                break;
            }
            textViewArr[i7] = new TextView(context);
            this.k1[i7].setTextSize(1, 12.0f);
            this.k1[i7].setTextColor(-1);
            this.k1[i7].setTypeface(bm.o());
            this.k1[i7].setPadding(bm.M(10.0f), 0, bm.M(10.0f), 0);
            this.k1[i7].setGravity(16);
            this.k1[i7].setSingleLine(true);
            this.j1.addView(this.k1[i7], x2f.o(-2, -1));
            TextView[] textViewArr2 = this.k1;
            if (i7 == 0) {
                textViewArr2[i7].setText(fi6.M0(2131742806, null));
            } else if (i7 == 1) {
                textViewArr2[i7].setText(fi6.M0(2131742804, null));
            } else {
                textViewArr2[i7].setText(fi6.M0(2131742805, null));
            }
            this.k1[i7].setOnClickListener(new w0(this, i7, (byte) 9));
            i7++;
        }
        if (z) {
            this.h1.setCurrentItem(1);
        }
    }

    public final void z0(int i) {
        int i2;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        int i3 = vxb.Yg;
        de deVar = alertDialog$Builder.a;
        deVar.J = i3;
        sf5 sf5Var = this.n1.b;
        sf5Var.m2 = false;
        deVar.S = fi6.M0(2131742880, null);
        if (i == 0) {
            if (sf5Var.P2.b.rtmp_stream) {
                i2 = 2131742883;
            } else {
                i2 = 2131742881;
            }
            deVar.U = fi6.M0(i2, null);
        } else {
            int i4 = 2131742882;
            if (bf2.W(sf5Var.O2)) {
                if (!sf5Var.P2.b.rtmp_stream) {
                    i4 = 2131743011;
                }
                deVar.U = fi6.M0(i4, null);
            } else {
                if (!sf5Var.P2.b.rtmp_stream) {
                    i4 = 2131742879;
                }
                deVar.U = fi6.M0(i4, null);
            }
        }
        deVar.y0 = false;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(vxb.R(getContext(), vxb.v0(null, vxb.Wh, false), vxb.v0(null, vxb.Xh, false)));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i5 = vxb.Wg;
        xyb.X(editTextBoldCursor, i5, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setHint(fi6.M0(2131742897, null));
        editTextBoldCursor.setImeOptions(6);
        xyb.D(editTextBoldCursor, vxb.Xg, null);
        xyb.l(editTextBoldCursor, 30, i5, null);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, bm.M(4.0f), 0, 0);
        linearLayout.addView(editTextBoldCursor, x2f.t(-1, 36, 51, 24, 0, 24, 12));
        editTextBoldCursor.setOnEditorActionListener(new bi4(alertDialog$Builder, (byte) 2));
        deVar.k(vxb.v0(null, vxb.Og, false));
        deVar.setOnShowListener(new oe5(this, deVar, editTextBoldCursor, (byte) 1));
        deVar.setOnDismissListener(new di4(editTextBoldCursor, (byte) 2));
        alertDialog$Builder.j(fi6.M0(2131744475, null), new wf(this, editTextBoldCursor, i, (byte) 6));
        alertDialog$Builder.g(fi6.M0(2131752564, null), new ai4(editTextBoldCursor, (byte) 2));
        deVar.k(vxb.v0(null, vxb.dh, false));
        deVar.show();
        deVar.p(vxb.v0(null, i5, false));
        editTextBoldCursor.requestFocus();
    }
}
