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
public final class ff5 extends fi5 {
    public final kf5 n1;

    public ff5(kf5 kf5Var, Context context, TLRPC.Chat chat, boolean z) {
        super(context, false);
        int i;
        int i2;
        int i3;
        this.n1 = kf5Var;
        int i4 = p0c.Og;
        int v0 = p0c.v0(null, i4, false);
        r1c.x(this.b, this.q0, i4, null, PorterDuff.Mode.MULTIPLY);
        bi5 bi5Var = new bi5(this, context);
        this.b = bi5Var;
        bi5Var.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setBackgroundDrawable(this.q0);
        ViewGroup viewGroup = this.b;
        int i5 = this.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        TextView textView = new TextView(getContext());
        if (bf2.W(chat)) {
            textView.setText(wi6.M0(2131742939, null));
        } else {
            textView.setText(wi6.M0(2131742721, null));
        }
        textView.setTextColor(-1);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(bm.o());
        if (wi6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        ViewGroup viewGroup2 = this.b;
        if (wi6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        viewGroup2.addView(textView, o6f.d(-2, -2.0f, i2 | 48, 24.0f, 29.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(getContext());
        textView2.setText(wi6.M0(2131742720, null));
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 14.0f);
        if (wi6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 48);
        this.b.addView(textView2, o6f.d(-2, -2.0f, (wi6.a0 ? 5 : 3) | 48, 24.0f, 62.0f, 24.0f, 0.0f));
        this.k1 = new TextView[3];
        yvc yvcVar = new yvc(context);
        this.h1 = yvcVar;
        yvcVar.setClipChildren(false);
        yvcVar.setOffscreenPageLimit(4);
        yvcVar.setClipToPadding(false);
        bm.A3(yvcVar, 2130706432);
        yvcVar.setAdapter(new ei5(this, (byte) 0));
        yvcVar.setPageMargin(0);
        this.b.addView(yvcVar, o6f.d(-1, -1.0f, 1, 0.0f, 100.0f, 0.0f, 130.0f));
        yvcVar.b(new ci5(this));
        View view = new View(getContext());
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        view.setBackground(new GradientDrawable(orientation, new int[]{v0, 0}));
        this.b.addView(view, o6f.d(120, -1.0f, 51, 0.0f, 100.0f, 0.0f, 130.0f));
        View view2 = new View(getContext());
        view2.setBackground(new GradientDrawable(orientation, new int[]{0, v0}));
        this.b.addView(view2, o6f.d(120, -1.0f, 53, 0.0f, 100.0f, 0.0f, 130.0f));
        di5 di5Var = new di5(this, getContext());
        this.i1 = di5Var;
        di5Var.setMinWidth(bm.M(64.0f));
        di5Var.setTag(-1);
        di5Var.setTextSize(1, 14.0f);
        int i6 = p0c.Wg;
        r1c.X(di5Var, i6, null);
        di5Var.setGravity(17);
        di5Var.setTypeface(bm.o());
        di5Var.setText(wi6.M0(2131742722, null));
        int M = bm.M(6.0f);
        int p = fp2.p(p0c.v0(null, i6, false), 76);
        di5Var.setForeground(p0c.h0(M, M, M, M, 0, p, p));
        di5Var.setPadding(0, bm.M(12.0f), 0, bm.M(12.0f));
        di5Var.setOnClickListener(new uf5(this, (byte) 4));
        this.b.addView(di5Var, o6f.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.j1 = linearLayout;
        this.b.addView(linearLayout, o6f.e(-2, 64, 80));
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
            this.j1.addView(this.k1[i7], o6f.o(-2, -1));
            TextView[] textViewArr2 = this.k1;
            if (i7 == 0) {
                textViewArr2[i7].setText(wi6.M0(2131742725, null));
            } else if (i7 == 1) {
                textViewArr2[i7].setText(wi6.M0(2131742723, null));
            } else {
                textViewArr2[i7].setText(wi6.M0(2131742724, null));
            }
            this.k1[i7].setOnClickListener(new w0(this, i7, (byte) 9));
            i7++;
        }
        if (z) {
            this.h1.setCurrentItem(1);
        }
    }

    public final void A0(int i) {
        int i2;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        int i3 = p0c.Yg;
        de deVar = alertDialog$Builder.a;
        deVar.J = i3;
        jg5 jg5Var = this.n1.b;
        jg5Var.m2 = false;
        deVar.S = wi6.M0(2131742799, null);
        if (i == 0) {
            if (jg5Var.P2.b.rtmp_stream) {
                i2 = 2131742802;
            } else {
                i2 = 2131742800;
            }
            deVar.U = wi6.M0(i2, null);
        } else {
            int i4 = 2131742801;
            if (bf2.W(jg5Var.O2)) {
                if (!jg5Var.P2.b.rtmp_stream) {
                    i4 = 2131742930;
                }
                deVar.U = wi6.M0(i4, null);
            } else {
                if (!jg5Var.P2.b.rtmp_stream) {
                    i4 = 2131742798;
                }
                deVar.U = wi6.M0(i4, null);
            }
        }
        deVar.y0 = false;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(p0c.S(getContext(), p0c.v0(null, p0c.Wh, false), p0c.v0(null, p0c.Xh, false)));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i5 = p0c.Wg;
        r1c.X(editTextBoldCursor, i5, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setHint(wi6.M0(2131742816, null));
        editTextBoldCursor.setImeOptions(6);
        r1c.D(editTextBoldCursor, p0c.Xg, null);
        r1c.l(editTextBoldCursor, 30, i5, null);
        editTextBoldCursor.setCursorSize(bm.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, bm.M(4.0f), 0, 0);
        linearLayout.addView(editTextBoldCursor, o6f.t(-1, 36, 51, 24, 0, 24, 12));
        editTextBoldCursor.setOnEditorActionListener(new bi4(alertDialog$Builder, (byte) 2));
        deVar.k(p0c.v0(null, p0c.Og, false));
        deVar.setOnShowListener(new df5(this, deVar, editTextBoldCursor, (byte) 1));
        deVar.setOnDismissListener(new di4(editTextBoldCursor, (byte) 2));
        alertDialog$Builder.j(wi6.M0(2131744396, null), new wf(this, editTextBoldCursor, i, (byte) 6));
        alertDialog$Builder.g(wi6.M0(2131752564, null), new ai4(editTextBoldCursor, (byte) 2));
        deVar.k(p0c.v0(null, p0c.dh, false));
        deVar.show();
        deVar.p(p0c.v0(null, i5, false));
        editTextBoldCursor.requestFocus();
    }
}
