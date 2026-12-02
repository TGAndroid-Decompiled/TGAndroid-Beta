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
public final class ac5 extends cf5 {
    public final fc5 n1;

    public ac5(fc5 fc5Var, Context context, TLRPC.Chat chat, boolean z) {
        super(context, false);
        int i;
        int i2;
        int i3;
        this.n1 = fc5Var;
        int i4 = xtb.Wg;
        int w0 = xtb.w0(null, i4, false);
        vub.x(this.b, this.q0, i4, null, PorterDuff.Mode.MULTIPLY);
        ye5 ye5Var = new ye5(this, context);
        this.b = ye5Var;
        ye5Var.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setBackgroundDrawable(this.q0);
        ViewGroup viewGroup = this.b;
        int i5 = this.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        TextView textView = new TextView(getContext());
        if (ne2.W(chat)) {
            textView.setText(pf6.M0(2131743104, null));
        } else {
            textView.setText(pf6.M0(2131742886, null));
        }
        textView.setTextColor(-1);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(ol.o());
        if (pf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        ViewGroup viewGroup2 = this.b;
        if (pf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        viewGroup2.addView(textView, tye.d(-2, -2.0f, i2 | 48, 24.0f, 29.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(getContext());
        textView2.setText(pf6.M0(2131742885, null));
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 14.0f);
        if (pf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 48);
        this.b.addView(textView2, tye.d(-2, -2.0f, (pf6.a0 ? 5 : 3) | 48, 24.0f, 62.0f, 24.0f, 0.0f));
        this.k1 = new TextView[3];
        goc gocVar = new goc(context);
        this.h1 = gocVar;
        gocVar.setClipChildren(false);
        gocVar.setOffscreenPageLimit(4);
        gocVar.setClipToPadding(false);
        ol.x3(gocVar, 2130706432);
        gocVar.setAdapter(new bf5(this, (byte) 0));
        gocVar.setPageMargin(0);
        this.b.addView(gocVar, tye.d(-1, -1.0f, 1, 0.0f, 100.0f, 0.0f, 130.0f));
        gocVar.b(new ze5(this));
        View view = new View(getContext());
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        view.setBackground(new GradientDrawable(orientation, new int[]{w0, 0}));
        this.b.addView(view, tye.d(120, -1.0f, 51, 0.0f, 100.0f, 0.0f, 130.0f));
        View view2 = new View(getContext());
        view2.setBackground(new GradientDrawable(orientation, new int[]{0, w0}));
        this.b.addView(view2, tye.d(120, -1.0f, 53, 0.0f, 100.0f, 0.0f, 130.0f));
        af5 af5Var = new af5(this, getContext());
        this.i1 = af5Var;
        af5Var.setMinWidth(ol.M(64.0f));
        af5Var.setTag(-1);
        af5Var.setTextSize(1, 14.0f);
        int i6 = xtb.eh;
        vub.X(af5Var, i6, null);
        af5Var.setGravity(17);
        af5Var.setTypeface(ol.o());
        af5Var.setText(pf6.M0(2131742887, null));
        int M = ol.M(6.0f);
        int o = lo2.o(xtb.w0(null, i6, false), 76);
        af5Var.setForeground(xtb.i0(M, M, M, M, 0, o, o));
        af5Var.setPadding(0, ol.M(12.0f), 0, ol.M(12.0f));
        af5Var.setOnClickListener(new ne5(this, (byte) 1));
        this.b.addView(af5Var, tye.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.j1 = linearLayout;
        this.b.addView(linearLayout, tye.e(-2, 64, 80));
        int i7 = 0;
        while (true) {
            TextView[] textViewArr = this.k1;
            if (i7 >= textViewArr.length) {
                break;
            }
            textViewArr[i7] = new TextView(context);
            this.k1[i7].setTextSize(1, 12.0f);
            this.k1[i7].setTextColor(-1);
            this.k1[i7].setTypeface(ol.o());
            this.k1[i7].setPadding(ol.M(10.0f), 0, ol.M(10.0f), 0);
            this.k1[i7].setGravity(16);
            this.k1[i7].setSingleLine(true);
            this.j1.addView(this.k1[i7], tye.o(-2, -1));
            TextView[] textViewArr2 = this.k1;
            if (i7 == 0) {
                textViewArr2[i7].setText(pf6.M0(2131742890, null));
            } else if (i7 == 1) {
                textViewArr2[i7].setText(pf6.M0(2131742888, null));
            } else {
                textViewArr2[i7].setText(pf6.M0(2131742889, null));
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
        int i3 = xtb.gh;
        pd pdVar = alertDialog$Builder.a;
        pdVar.J = i3;
        ed5 ed5Var = this.n1.b;
        ed5Var.m2 = false;
        pdVar.S = pf6.M0(2131742964, null);
        if (i == 0) {
            if (ed5Var.P2.b.rtmp_stream) {
                i2 = 2131742967;
            } else {
                i2 = 2131742965;
            }
            pdVar.U = pf6.M0(i2, null);
        } else {
            int i4 = 2131742966;
            if (ne2.W(ed5Var.O2)) {
                if (!ed5Var.P2.b.rtmp_stream) {
                    i4 = 2131743095;
                }
                pdVar.U = pf6.M0(i4, null);
            } else {
                if (!ed5Var.P2.b.rtmp_stream) {
                    i4 = 2131742963;
                }
                pdVar.U = pf6.M0(i4, null);
            }
        }
        pdVar.z0 = false;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(xtb.U(getContext(), xtb.w0(null, xtb.ei, false), xtb.w0(null, xtb.fi, false)));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i5 = xtb.eh;
        vub.X(editTextBoldCursor, i5, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setHint(pf6.M0(2131742981, null));
        editTextBoldCursor.setImeOptions(6);
        vub.D(editTextBoldCursor, xtb.fh, null);
        vub.l(editTextBoldCursor, 30, i5, null);
        editTextBoldCursor.setCursorSize(ol.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, ol.M(4.0f), 0, 0);
        linearLayout.addView(editTextBoldCursor, tye.t(-1, 36, 51, 24, 0, 24, 12));
        editTextBoldCursor.setOnEditorActionListener(new xg4(alertDialog$Builder, (byte) 2));
        pdVar.j(xtb.w0(null, xtb.Wg, false));
        pdVar.setOnShowListener(new zb5(this, pdVar, editTextBoldCursor, (byte) 1));
        pdVar.setOnDismissListener(new zg4(editTextBoldCursor, (byte) 2));
        alertDialog$Builder.j(pf6.M0(2131744558, null), new jf(this, editTextBoldCursor, i, (byte) 6));
        alertDialog$Builder.g(pf6.M0(2131752562, null), new wg4(editTextBoldCursor, (byte) 2));
        pdVar.j(xtb.w0(null, xtb.lh, false));
        pdVar.show();
        pdVar.o(xtb.w0(null, i5, false));
        editTextBoldCursor.requestFocus();
    }
}
