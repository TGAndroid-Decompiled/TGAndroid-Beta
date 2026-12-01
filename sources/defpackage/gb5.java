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
public final class gb5 extends ie5 {
    public final lb5 n1;

    public gb5(lb5 lb5Var, Context context, TLRPC.Chat chat, boolean z) {
        super(context, false);
        int i;
        int i2;
        int i3;
        this.n1 = lb5Var;
        int i4 = ctb.Wg;
        int w0 = ctb.w0(null, i4, false);
        aub.x(this.b, this.q0, i4, null, PorterDuff.Mode.MULTIPLY);
        ee5 ee5Var = new ee5(this, context);
        this.b = ee5Var;
        ee5Var.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setBackgroundDrawable(this.q0);
        ViewGroup viewGroup = this.b;
        int i5 = this.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        TextView textView = new TextView(getContext());
        if (ae2.W(chat)) {
            textView.setText(ve6.M0(2131743110, null));
        } else {
            textView.setText(ve6.M0(2131742892, null));
        }
        textView.setTextColor(-1);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(gl.o());
        if (ve6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        ViewGroup viewGroup2 = this.b;
        if (ve6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        viewGroup2.addView(textView, uxe.d(-2, -2.0f, i2 | 48, 24.0f, 29.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(getContext());
        textView2.setText(ve6.M0(2131742891, null));
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 14.0f);
        if (ve6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 48);
        this.b.addView(textView2, uxe.d(-2, -2.0f, (ve6.a0 ? 5 : 3) | 48, 24.0f, 62.0f, 24.0f, 0.0f));
        this.k1 = new TextView[3];
        hnc hncVar = new hnc(context);
        this.h1 = hncVar;
        hncVar.setClipChildren(false);
        hncVar.setOffscreenPageLimit(4);
        hncVar.setClipToPadding(false);
        gl.x3(hncVar, 2130706432);
        hncVar.setAdapter(new he5(this, (byte) 0));
        hncVar.setPageMargin(0);
        this.b.addView(hncVar, uxe.d(-1, -1.0f, 1, 0.0f, 100.0f, 0.0f, 130.0f));
        hncVar.b(new fe5(this));
        View view = new View(getContext());
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        view.setBackground(new GradientDrawable(orientation, new int[]{w0, 0}));
        this.b.addView(view, uxe.d(120, -1.0f, 51, 0.0f, 100.0f, 0.0f, 130.0f));
        View view2 = new View(getContext());
        view2.setBackground(new GradientDrawable(orientation, new int[]{0, w0}));
        this.b.addView(view2, uxe.d(120, -1.0f, 53, 0.0f, 100.0f, 0.0f, 130.0f));
        ge5 ge5Var = new ge5(this, getContext());
        this.i1 = ge5Var;
        ge5Var.setMinWidth(gl.M(64.0f));
        ge5Var.setTag(-1);
        ge5Var.setTextSize(1, 14.0f);
        int i6 = ctb.eh;
        aub.X(ge5Var, i6, null);
        ge5Var.setGravity(17);
        ge5Var.setTypeface(gl.o());
        ge5Var.setText(ve6.M0(2131742893, null));
        int M = gl.M(6.0f);
        int o = yn2.o(ctb.w0(null, i6, false), 76);
        ge5Var.setForeground(ctb.i0(M, M, M, M, 0, o, o));
        ge5Var.setPadding(0, gl.M(12.0f), 0, gl.M(12.0f));
        ge5Var.setOnClickListener(new td5(this, (byte) 1));
        this.b.addView(ge5Var, uxe.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.j1 = linearLayout;
        this.b.addView(linearLayout, uxe.e(-2, 64, 80));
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
            this.j1.addView(this.k1[i7], uxe.o(-2, -1));
            TextView[] textViewArr2 = this.k1;
            if (i7 == 0) {
                textViewArr2[i7].setText(ve6.M0(2131742896, null));
            } else if (i7 == 1) {
                textViewArr2[i7].setText(ve6.M0(2131742894, null));
            } else {
                textViewArr2[i7].setText(ve6.M0(2131742895, null));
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
        int i3 = ctb.gh;
        hd hdVar = alertDialog$Builder.a;
        hdVar.J = i3;
        jc5 jc5Var = this.n1.b;
        jc5Var.m2 = false;
        hdVar.S = ve6.M0(2131742970, null);
        if (i == 0) {
            if (jc5Var.P2.b.rtmp_stream) {
                i2 = 2131742973;
            } else {
                i2 = 2131742971;
            }
            hdVar.U = ve6.M0(i2, null);
        } else {
            int i4 = 2131742972;
            if (ae2.W(jc5Var.O2)) {
                if (!jc5Var.P2.b.rtmp_stream) {
                    i4 = 2131743101;
                }
                hdVar.U = ve6.M0(i4, null);
            } else {
                if (!jc5Var.P2.b.rtmp_stream) {
                    i4 = 2131742969;
                }
                hdVar.U = ve6.M0(i4, null);
            }
        }
        hdVar.z0 = false;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(ctb.U(getContext(), ctb.w0(null, ctb.ei, false), ctb.w0(null, ctb.fi, false)));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i5 = ctb.eh;
        aub.X(editTextBoldCursor, i5, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setHint(ve6.M0(2131742987, null));
        editTextBoldCursor.setImeOptions(6);
        aub.D(editTextBoldCursor, ctb.fh, null);
        aub.l(editTextBoldCursor, 30, i5, null);
        editTextBoldCursor.setCursorSize(gl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, gl.M(4.0f), 0, 0);
        linearLayout.addView(editTextBoldCursor, uxe.t(-1, 36, 51, 24, 0, 24, 12));
        editTextBoldCursor.setOnEditorActionListener(new cg4(alertDialog$Builder, (byte) 2));
        hdVar.j(ctb.w0(null, ctb.Wg, false));
        hdVar.setOnShowListener(new fb5(this, hdVar, editTextBoldCursor, (byte) 1));
        hdVar.setOnDismissListener(new eg4(editTextBoldCursor, (byte) 2));
        alertDialog$Builder.j(ve6.M0(2131744564, null), new af(this, editTextBoldCursor, i, (byte) 6));
        alertDialog$Builder.g(ve6.M0(2131752562, null), new bg4(editTextBoldCursor, (byte) 2));
        hdVar.j(ctb.w0(null, ctb.lh, false));
        hdVar.show();
        hdVar.o(ctb.w0(null, i5, false));
        editTextBoldCursor.requestFocus();
    }
}
