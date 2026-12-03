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
public final class bc5 extends df5 {
    public final gc5 n1;

    public bc5(gc5 gc5Var, Context context, TLRPC.Chat chat, boolean z) {
        super(context, false);
        int i;
        int i2;
        int i3;
        this.n1 = gc5Var;
        int i4 = wtb.Wg;
        int w0 = wtb.w0(null, i4, false);
        uub.x(this.b, this.q0, i4, null, PorterDuff.Mode.MULTIPLY);
        ze5 ze5Var = new ze5(this, context);
        this.b = ze5Var;
        ze5Var.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setBackgroundDrawable(this.q0);
        ViewGroup viewGroup = this.b;
        int i5 = this.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        TextView textView = new TextView(getContext());
        if (oe2.W(chat)) {
            textView.setText(qf6.M0(2131743102, null));
        } else {
            textView.setText(qf6.M0(2131742884, null));
        }
        textView.setTextColor(-1);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(pl.o());
        if (qf6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        ViewGroup viewGroup2 = this.b;
        if (qf6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        viewGroup2.addView(textView, sye.d(-2, -2.0f, i2 | 48, 24.0f, 29.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(getContext());
        textView2.setText(qf6.M0(2131742883, null));
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 14.0f);
        if (qf6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 48);
        this.b.addView(textView2, sye.d(-2, -2.0f, (qf6.a0 ? 5 : 3) | 48, 24.0f, 62.0f, 24.0f, 0.0f));
        this.k1 = new TextView[3];
        goc gocVar = new goc(context);
        this.h1 = gocVar;
        gocVar.setClipChildren(false);
        gocVar.setOffscreenPageLimit(4);
        gocVar.setClipToPadding(false);
        pl.y3(gocVar, 2130706432);
        gocVar.setAdapter(new cf5(this, (byte) 0));
        gocVar.setPageMargin(0);
        this.b.addView(gocVar, sye.d(-1, -1.0f, 1, 0.0f, 100.0f, 0.0f, 130.0f));
        gocVar.b(new af5(this));
        View view = new View(getContext());
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        view.setBackground(new GradientDrawable(orientation, new int[]{w0, 0}));
        this.b.addView(view, sye.d(120, -1.0f, 51, 0.0f, 100.0f, 0.0f, 130.0f));
        View view2 = new View(getContext());
        view2.setBackground(new GradientDrawable(orientation, new int[]{0, w0}));
        this.b.addView(view2, sye.d(120, -1.0f, 53, 0.0f, 100.0f, 0.0f, 130.0f));
        bf5 bf5Var = new bf5(this, getContext());
        this.i1 = bf5Var;
        bf5Var.setMinWidth(pl.M(64.0f));
        bf5Var.setTag(-1);
        bf5Var.setTextSize(1, 14.0f);
        int i6 = wtb.eh;
        uub.X(bf5Var, i6, null);
        bf5Var.setGravity(17);
        bf5Var.setTypeface(pl.o());
        bf5Var.setText(qf6.M0(2131742885, null));
        int M = pl.M(6.0f);
        int o = mo2.o(wtb.w0(null, i6, false), 76);
        bf5Var.setForeground(wtb.i0(M, M, M, M, 0, o, o));
        bf5Var.setPadding(0, pl.M(12.0f), 0, pl.M(12.0f));
        bf5Var.setOnClickListener(new oe5(this, (byte) 1));
        this.b.addView(bf5Var, sye.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.j1 = linearLayout;
        this.b.addView(linearLayout, sye.e(-2, 64, 80));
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
            this.j1.addView(this.k1[i7], sye.o(-2, -1));
            TextView[] textViewArr2 = this.k1;
            if (i7 == 0) {
                textViewArr2[i7].setText(qf6.M0(2131742888, null));
            } else if (i7 == 1) {
                textViewArr2[i7].setText(qf6.M0(2131742886, null));
            } else {
                textViewArr2[i7].setText(qf6.M0(2131742887, null));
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
        int i3 = wtb.gh;
        qd qdVar = alertDialog$Builder.a;
        qdVar.J = i3;
        fd5 fd5Var = this.n1.b;
        fd5Var.m2 = false;
        qdVar.S = qf6.M0(2131742962, null);
        if (i == 0) {
            if (fd5Var.P2.b.rtmp_stream) {
                i2 = 2131742965;
            } else {
                i2 = 2131742963;
            }
            qdVar.U = qf6.M0(i2, null);
        } else {
            int i4 = 2131742964;
            if (oe2.W(fd5Var.O2)) {
                if (!fd5Var.P2.b.rtmp_stream) {
                    i4 = 2131743093;
                }
                qdVar.U = qf6.M0(i4, null);
            } else {
                if (!fd5Var.P2.b.rtmp_stream) {
                    i4 = 2131742961;
                }
                qdVar.U = qf6.M0(i4, null);
            }
        }
        qdVar.z0 = false;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(wtb.U(getContext(), wtb.w0(null, wtb.ei, false), wtb.w0(null, wtb.fi, false)));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i5 = wtb.eh;
        uub.X(editTextBoldCursor, i5, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setHint(qf6.M0(2131742979, null));
        editTextBoldCursor.setImeOptions(6);
        uub.D(editTextBoldCursor, wtb.fh, null);
        uub.l(editTextBoldCursor, 30, i5, null);
        editTextBoldCursor.setCursorSize(pl.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, pl.M(4.0f), 0, 0);
        linearLayout.addView(editTextBoldCursor, sye.t(-1, 36, 51, 24, 0, 24, 12));
        editTextBoldCursor.setOnEditorActionListener(new xg4(alertDialog$Builder, (byte) 2));
        qdVar.j(wtb.w0(null, wtb.Wg, false));
        qdVar.setOnShowListener(new ac5(this, qdVar, editTextBoldCursor, (byte) 1));
        qdVar.setOnDismissListener(new zg4(editTextBoldCursor, (byte) 2));
        alertDialog$Builder.j(qf6.M0(2131744556, null), new kf(this, editTextBoldCursor, i, (byte) 6));
        alertDialog$Builder.g(qf6.M0(2131752562, null), new wg4(editTextBoldCursor, (byte) 2));
        qdVar.j(wtb.w0(null, wtb.lh, false));
        qdVar.show();
        qdVar.o(wtb.w0(null, i5, false));
        editTextBoldCursor.requestFocus();
    }
}
