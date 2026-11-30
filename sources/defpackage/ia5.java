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
public final class ia5 extends jd5 {
    public final na5 r1;

    public ia5(na5 na5Var, Context context, TLRPC.Chat chat, boolean z) {
        super(context, false);
        int i;
        int i2;
        int i3;
        this.r1 = na5Var;
        int i4 = xrb.Wg;
        int w0 = xrb.w0(null, i4, false);
        vsb.x(this.b, this.s0, i4, null, PorterDuff.Mode.MULTIPLY);
        fd5 fd5Var = new fd5(this, context);
        this.b = fd5Var;
        fd5Var.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setBackgroundDrawable(this.s0);
        ViewGroup viewGroup = this.b;
        int i5 = this.u0;
        viewGroup.setPadding(i5, 0, i5, 0);
        TextView textView = new TextView(getContext());
        if (gd2.W(chat)) {
            textView.setText(xd6.M0(2131743110, null));
        } else {
            textView.setText(xd6.M0(2131742892, null));
        }
        textView.setTextColor(-1);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(hl.o());
        if (xd6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        ViewGroup viewGroup2 = this.b;
        if (xd6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        viewGroup2.addView(textView, rwe.d(-2, -2.0f, i2 | 48, 24.0f, 29.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(getContext());
        textView2.setText(xd6.M0(2131742891, null));
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 14.0f);
        if (xd6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 48);
        this.b.addView(textView2, rwe.d(-2, -2.0f, (xd6.a0 ? 5 : 3) | 48, 24.0f, 62.0f, 24.0f, 0.0f));
        this.o1 = new TextView[3];
        emc emcVar = new emc(context);
        this.l1 = emcVar;
        emcVar.setClipChildren(false);
        emcVar.setOffscreenPageLimit(4);
        emcVar.setClipToPadding(false);
        hl.x3(emcVar, 2130706432);
        emcVar.setAdapter(new id5(this, (byte) 0));
        emcVar.setPageMargin(0);
        this.b.addView(emcVar, rwe.d(-1, -1.0f, 1, 0.0f, 100.0f, 0.0f, 130.0f));
        emcVar.b(new gd5(this));
        View view = new View(getContext());
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        view.setBackground(new GradientDrawable(orientation, new int[]{w0, 0}));
        this.b.addView(view, rwe.d(120, -1.0f, 51, 0.0f, 100.0f, 0.0f, 130.0f));
        View view2 = new View(getContext());
        view2.setBackground(new GradientDrawable(orientation, new int[]{0, w0}));
        this.b.addView(view2, rwe.d(120, -1.0f, 53, 0.0f, 100.0f, 0.0f, 130.0f));
        hd5 hd5Var = new hd5(this, getContext());
        this.m1 = hd5Var;
        hd5Var.setMinWidth(hl.M(64.0f));
        hd5Var.setTag(-1);
        hd5Var.setTextSize(1, 14.0f);
        int i6 = xrb.eh;
        vsb.X(hd5Var, i6, null);
        hd5Var.setGravity(17);
        hd5Var.setTypeface(hl.o());
        hd5Var.setText(xd6.M0(2131742893, null));
        int M = hl.M(6.0f);
        int o = fn2.o(xrb.w0(null, i6, false), 76);
        hd5Var.setForeground(xrb.i0(M, M, M, M, 0, o, o));
        hd5Var.setPadding(0, hl.M(12.0f), 0, hl.M(12.0f));
        hd5Var.setOnClickListener(new uc5(this, (byte) 1));
        this.b.addView(hd5Var, rwe.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.n1 = linearLayout;
        this.b.addView(linearLayout, rwe.e(-2, 64, 80));
        int i7 = 0;
        while (true) {
            TextView[] textViewArr = this.o1;
            if (i7 >= textViewArr.length) {
                break;
            }
            textViewArr[i7] = new TextView(context);
            this.o1[i7].setTextSize(1, 12.0f);
            this.o1[i7].setTextColor(-1);
            this.o1[i7].setTypeface(hl.o());
            this.o1[i7].setPadding(hl.M(10.0f), 0, hl.M(10.0f), 0);
            this.o1[i7].setGravity(16);
            this.o1[i7].setSingleLine(true);
            this.n1.addView(this.o1[i7], rwe.o(-2, -1));
            TextView[] textViewArr2 = this.o1;
            if (i7 == 0) {
                textViewArr2[i7].setText(xd6.M0(2131742896, null));
            } else if (i7 == 1) {
                textViewArr2[i7].setText(xd6.M0(2131742894, null));
            } else {
                textViewArr2[i7].setText(xd6.M0(2131742895, null));
            }
            this.o1[i7].setOnClickListener(new w0(this, i7, (byte) 8));
            i7++;
        }
        if (z) {
            this.l1.setCurrentItem(1);
        }
    }

    public final void F0(int i) {
        int i2;
        AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(getContext());
        int i3 = xrb.gh;
        id idVar = alertDialog$Builder.a;
        idVar.J = i3;
        lb5 lb5Var = this.r1.b;
        lb5Var.q2 = false;
        idVar.S = xd6.M0(2131742970, null);
        if (i == 0) {
            if (lb5Var.T2.b.rtmp_stream) {
                i2 = 2131742973;
            } else {
                i2 = 2131742971;
            }
            idVar.U = xd6.M0(i2, null);
        } else {
            int i4 = 2131742972;
            if (gd2.W(lb5Var.S2)) {
                if (!lb5Var.T2.b.rtmp_stream) {
                    i4 = 2131743101;
                }
                idVar.U = xd6.M0(i4, null);
            } else {
                if (!lb5Var.T2.b.rtmp_stream) {
                    i4 = 2131742969;
                }
                idVar.U = xd6.M0(i4, null);
            }
        }
        idVar.z0 = false;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(xrb.U(getContext(), xrb.w0(null, xrb.ei, false), xrb.w0(null, xrb.fi, false)));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i5 = xrb.eh;
        vsb.X(editTextBoldCursor, i5, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setHint(xd6.M0(2131742987, null));
        editTextBoldCursor.setImeOptions(6);
        vsb.D(editTextBoldCursor, xrb.fh, null);
        vsb.l(editTextBoldCursor, 30, i5, null);
        editTextBoldCursor.setCursorSize(hl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, hl.M(4.0f), 0, 0);
        linearLayout.addView(editTextBoldCursor, rwe.t(-1, 36, 51, 24, 0, 24, 12));
        editTextBoldCursor.setOnEditorActionListener(new gf4(alertDialog$Builder, (byte) 2));
        idVar.j(xrb.w0(null, xrb.Wg, false));
        idVar.setOnShowListener(new ha5(this, idVar, editTextBoldCursor, (byte) 1));
        idVar.setOnDismissListener(new if4(editTextBoldCursor, (byte) 2));
        alertDialog$Builder.j(xd6.M0(2131744564, null), new bf(this, editTextBoldCursor, i, (byte) 6));
        alertDialog$Builder.g(xd6.M0(2131752562, null), new ff4(editTextBoldCursor, (byte) 2));
        idVar.j(xrb.w0(null, xrb.lh, false));
        idVar.show();
        idVar.o(xrb.w0(null, i5, false));
        editTextBoldCursor.requestFocus();
    }
}
