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
public final class fb5 extends he5 {
    public final kb5 n1;

    public fb5(kb5 kb5Var, Context context, TLRPC.Chat chat, boolean z) {
        super(context, false);
        int i;
        int i2;
        int i3;
        this.n1 = kb5Var;
        int i4 = zsb.Wg;
        int w0 = zsb.w0(null, i4, false);
        xtb.x(this.b, this.q0, i4, null, PorterDuff.Mode.MULTIPLY);
        de5 de5Var = new de5(this, context);
        this.b = de5Var;
        de5Var.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setBackgroundDrawable(this.q0);
        ViewGroup viewGroup = this.b;
        int i5 = this.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        TextView textView = new TextView(getContext());
        if (ae2.W(chat)) {
            textView.setText(ue6.M0(2131743110, null));
        } else {
            textView.setText(ue6.M0(2131742892, null));
        }
        textView.setTextColor(-1);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        if (ue6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        ViewGroup viewGroup2 = this.b;
        if (ue6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        viewGroup2.addView(textView, rxe.d(-2, -2.0f, i2 | 48, 24.0f, 29.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(getContext());
        textView2.setText(ue6.M0(2131742891, null));
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 14.0f);
        if (ue6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 48);
        this.b.addView(textView2, rxe.d(-2, -2.0f, (ue6.a0 ? 5 : 3) | 48, 24.0f, 62.0f, 24.0f, 0.0f));
        this.k1 = new TextView[3];
        enc encVar = new enc(context);
        this.h1 = encVar;
        encVar.setClipChildren(false);
        encVar.setOffscreenPageLimit(4);
        encVar.setClipToPadding(false);
        gl.x3(encVar, 2130706432);
        encVar.setAdapter(new ge5(this, (byte) 0));
        encVar.setPageMargin(0);
        this.b.addView(encVar, rxe.d(-1, -1.0f, 1, 0.0f, 100.0f, 0.0f, 130.0f));
        encVar.b(new ee5(this));
        View view = new View(getContext());
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        view.setBackground(new GradientDrawable(orientation, new int[]{w0, 0}));
        this.b.addView(view, rxe.d(120, -1.0f, 51, 0.0f, 100.0f, 0.0f, 130.0f));
        View view2 = new View(getContext());
        view2.setBackground(new GradientDrawable(orientation, new int[]{0, w0}));
        this.b.addView(view2, rxe.d(120, -1.0f, 53, 0.0f, 100.0f, 0.0f, 130.0f));
        fe5 fe5Var = new fe5(this, getContext());
        this.i1 = fe5Var;
        fe5Var.setMinWidth(gl.M(64.0f));
        fe5Var.setTag(-1);
        fe5Var.setTextSize(1, 14.0f);
        int i6 = zsb.eh;
        xtb.X(fe5Var, i6, null);
        fe5Var.setGravity(17);
        fe5Var.setTypeface(gl.o());
        fe5Var.setText(ue6.M0(2131742893, null));
        int M = gl.M(6.0f);
        int o = yn2.o(zsb.w0(null, i6, false), 76);
        fe5Var.setForeground(zsb.i0(M, M, M, M, 0, o, o));
        fe5Var.setPadding(0, gl.M(12.0f), 0, gl.M(12.0f));
        fe5Var.setOnClickListener(new sd5(this, (byte) 1));
        this.b.addView(fe5Var, rxe.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.j1 = linearLayout;
        this.b.addView(linearLayout, rxe.e(-2, 64, 80));
        int i7 = 0;
        while (true) {
            TextView[] textViewArr = this.k1;
            if (i7 >= textViewArr.length) {
                break;
            }
            textViewArr[i7] = new TextView(context);
            this.k1[i7].setTextSize(1, 12.0f);
            this.k1[i7].setTextColor(-1);
            this.k1[i7].setTypeface(gl.o());
            this.k1[i7].setPadding(gl.M(10.0f), 0, gl.M(10.0f), 0);
            this.k1[i7].setGravity(16);
            this.k1[i7].setSingleLine(true);
            this.j1.addView(this.k1[i7], rxe.o(-2, -1));
            TextView[] textViewArr2 = this.k1;
            if (i7 == 0) {
                textViewArr2[i7].setText(ue6.M0(2131742896, null));
            } else if (i7 == 1) {
                textViewArr2[i7].setText(ue6.M0(2131742894, null));
            } else {
                textViewArr2[i7].setText(ue6.M0(2131742895, null));
            }
            this.k1[i7].setOnClickListener(new w0(this, i7, (byte) 8));
            i7++;
        }
        if (z) {
            this.h1.setCurrentItem(1);
        }
    }

    public final void z0(int i) {
        int i2;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        int i3 = zsb.gh;
        hd hdVar = alertDialog$Builder.a;
        hdVar.J = i3;
        jc5 jc5Var = this.n1.b;
        jc5Var.m2 = false;
        hdVar.S = ue6.M0(2131742970, null);
        if (i == 0) {
            if (jc5Var.P2.b.rtmp_stream) {
                i2 = 2131742973;
            } else {
                i2 = 2131742971;
            }
            hdVar.U = ue6.M0(i2, null);
        } else {
            int i4 = 2131742972;
            if (ae2.W(jc5Var.O2)) {
                if (!jc5Var.P2.b.rtmp_stream) {
                    i4 = 2131743101;
                }
                hdVar.U = ue6.M0(i4, null);
            } else {
                if (!jc5Var.P2.b.rtmp_stream) {
                    i4 = 2131742969;
                }
                hdVar.U = ue6.M0(i4, null);
            }
        }
        hdVar.z0 = false;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(zsb.U(getContext(), zsb.w0(null, zsb.ei, false), zsb.w0(null, zsb.fi, false)));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i5 = zsb.eh;
        xtb.X(editTextBoldCursor, i5, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setHint(ue6.M0(2131742987, null));
        editTextBoldCursor.setImeOptions(6);
        xtb.D(editTextBoldCursor, zsb.fh, null);
        xtb.l(editTextBoldCursor, 30, i5, null);
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, gl.M(4.0f), 0, 0);
        linearLayout.addView(editTextBoldCursor, rxe.t(-1, 36, 51, 24, 0, 24, 12));
        editTextBoldCursor.setOnEditorActionListener(new bg4(alertDialog$Builder, (byte) 2));
        hdVar.j(zsb.w0(null, zsb.Wg, false));
        hdVar.setOnShowListener(new eb5(this, hdVar, editTextBoldCursor, (byte) 1));
        hdVar.setOnDismissListener(new dg4(editTextBoldCursor, (byte) 2));
        alertDialog$Builder.j(ue6.M0(2131744564, null), new af(this, editTextBoldCursor, i, (byte) 6));
        alertDialog$Builder.g(ue6.M0(2131752562, null), new ag4(editTextBoldCursor, (byte) 2));
        hdVar.j(zsb.w0(null, zsb.lh, false));
        hdVar.show();
        hdVar.o(zsb.w0(null, i5, false));
        editTextBoldCursor.requestFocus();
    }
}
