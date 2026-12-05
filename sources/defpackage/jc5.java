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
public final class jc5 extends kf5 {
    public final oc5 n1;

    public jc5(oc5 oc5Var, Context context, TLRPC.Chat chat, boolean z) {
        super(context, false);
        int i;
        int i2;
        int i3;
        this.n1 = oc5Var;
        int i4 = lvb.Wg;
        int w0 = lvb.w0(null, i4, false);
        jwb.x(this.b, this.q0, i4, null, PorterDuff.Mode.MULTIPLY);
        gf5 gf5Var = new gf5(this, context);
        this.b = gf5Var;
        gf5Var.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setBackgroundDrawable(this.q0);
        ViewGroup viewGroup = this.b;
        int i5 = this.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        TextView textView = new TextView(getContext());
        if (ne2.W(chat)) {
            textView.setText(ag6.M0(2131743059, null));
        } else {
            textView.setText(ag6.M0(2131742841, null));
        }
        textView.setTextColor(-1);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        if (ag6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        ViewGroup viewGroup2 = this.b;
        if (ag6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        viewGroup2.addView(textView, j0f.d(-2, -2.0f, i2 | 48, 24.0f, 29.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(getContext());
        textView2.setText(ag6.M0(2131742840, null));
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 14.0f);
        if (ag6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 48);
        this.b.addView(textView2, j0f.d(-2, -2.0f, (ag6.a0 ? 5 : 3) | 48, 24.0f, 62.0f, 24.0f, 0.0f));
        this.k1 = new TextView[3];
        vpc vpcVar = new vpc(context);
        this.h1 = vpcVar;
        vpcVar.setClipChildren(false);
        vpcVar.setOffscreenPageLimit(4);
        vpcVar.setClipToPadding(false);
        pl.y3(vpcVar, 2130706432);
        vpcVar.setAdapter(new jf5(this, (byte) 0));
        vpcVar.setPageMargin(0);
        this.b.addView(vpcVar, j0f.d(-1, -1.0f, 1, 0.0f, 100.0f, 0.0f, 130.0f));
        vpcVar.b(new hf5(this));
        View view = new View(getContext());
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        view.setBackground(new GradientDrawable(orientation, new int[]{w0, 0}));
        this.b.addView(view, j0f.d(120, -1.0f, 51, 0.0f, 100.0f, 0.0f, 130.0f));
        View view2 = new View(getContext());
        view2.setBackground(new GradientDrawable(orientation, new int[]{0, w0}));
        this.b.addView(view2, j0f.d(120, -1.0f, 53, 0.0f, 100.0f, 0.0f, 130.0f));
        if5 if5Var = new if5(this, getContext());
        this.i1 = if5Var;
        if5Var.setMinWidth(pl.M(64.0f));
        if5Var.setTag(-1);
        if5Var.setTextSize(1, 14.0f);
        int i6 = lvb.eh;
        jwb.X(if5Var, i6, null);
        if5Var.setGravity(17);
        if5Var.setTypeface(pl.o());
        if5Var.setText(ag6.M0(2131742842, null));
        int M = pl.M(6.0f);
        int o = mo2.o(lvb.w0(null, i6, false), 76);
        if5Var.setForeground(lvb.i0(M, M, M, M, 0, o, o));
        if5Var.setPadding(0, pl.M(12.0f), 0, pl.M(12.0f));
        if5Var.setOnClickListener(new ve5(this, (byte) 1));
        this.b.addView(if5Var, j0f.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.j1 = linearLayout;
        this.b.addView(linearLayout, j0f.e(-2, 64, 80));
        int i7 = 0;
        while (true) {
            TextView[] textViewArr = this.k1;
            if (i7 >= textViewArr.length) {
                break;
            }
            textViewArr[i7] = new TextView(context);
            this.k1[i7].setTextSize(1, 12.0f);
            this.k1[i7].setTextColor(-1);
            this.k1[i7].setTypeface(pl.o());
            this.k1[i7].setPadding(pl.M(10.0f), 0, pl.M(10.0f), 0);
            this.k1[i7].setGravity(16);
            this.k1[i7].setSingleLine(true);
            this.j1.addView(this.k1[i7], j0f.o(-2, -1));
            TextView[] textViewArr2 = this.k1;
            if (i7 == 0) {
                textViewArr2[i7].setText(ag6.M0(2131742845, null));
            } else if (i7 == 1) {
                textViewArr2[i7].setText(ag6.M0(2131742843, null));
            } else {
                textViewArr2[i7].setText(ag6.M0(2131742844, null));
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
        int i3 = lvb.gh;
        qd qdVar = alertDialog$Builder.a;
        qdVar.J = i3;
        nd5 nd5Var = this.n1.b;
        nd5Var.m2 = false;
        qdVar.S = ag6.M0(2131742919, null);
        if (i == 0) {
            if (nd5Var.P2.b.rtmp_stream) {
                i2 = 2131742922;
            } else {
                i2 = 2131742920;
            }
            qdVar.U = ag6.M0(i2, null);
        } else {
            int i4 = 2131742921;
            if (ne2.W(nd5Var.O2)) {
                if (!nd5Var.P2.b.rtmp_stream) {
                    i4 = 2131743050;
                }
                qdVar.U = ag6.M0(i4, null);
            } else {
                if (!nd5Var.P2.b.rtmp_stream) {
                    i4 = 2131742918;
                }
                qdVar.U = ag6.M0(i4, null);
            }
        }
        qdVar.z0 = false;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(lvb.U(getContext(), lvb.w0(null, lvb.ei, false), lvb.w0(null, lvb.fi, false)));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i5 = lvb.eh;
        jwb.X(editTextBoldCursor, i5, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setHint(ag6.M0(2131742936, null));
        editTextBoldCursor.setImeOptions(6);
        jwb.D(editTextBoldCursor, lvb.fh, null);
        jwb.l(editTextBoldCursor, 30, i5, null);
        editTextBoldCursor.setCursorSize(pl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, pl.M(4.0f), 0, 0);
        linearLayout.addView(editTextBoldCursor, j0f.t(-1, 36, 51, 24, 0, 24, 12));
        editTextBoldCursor.setOnEditorActionListener(new hh4(alertDialog$Builder, (byte) 2));
        qdVar.j(lvb.w0(null, lvb.Wg, false));
        qdVar.setOnShowListener(new ic5(this, qdVar, editTextBoldCursor, (byte) 1));
        qdVar.setOnDismissListener(new jh4(editTextBoldCursor, (byte) 2));
        alertDialog$Builder.j(ag6.M0(2131744513, null), new kf(this, editTextBoldCursor, i, (byte) 6));
        alertDialog$Builder.g(ag6.M0(2131752562, null), new gh4(editTextBoldCursor, (byte) 2));
        qdVar.j(lvb.w0(null, lvb.lh, false));
        qdVar.show();
        qdVar.o(lvb.w0(null, i5, false));
        editTextBoldCursor.requestFocus();
    }
}
