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
public final class ud5 extends ug5 {
    public final zd5 n1;

    public ud5(zd5 zd5Var, Context context, TLRPC.Chat chat, boolean z) {
        super(context, false);
        int i;
        int i2;
        int i3;
        this.n1 = zd5Var;
        int i4 = jwb.Ug;
        int x0 = jwb.x0(null, i4, false);
        hxb.x(this.b, this.q0, i4, null, PorterDuff.Mode.MULTIPLY);
        qg5 qg5Var = new qg5(this, context);
        this.b = qg5Var;
        qg5Var.setWillNotDraw(false);
        this.b.setClipChildren(false);
        this.b.setBackgroundDrawable(this.q0);
        ViewGroup viewGroup = this.b;
        int i5 = this.s0;
        viewGroup.setPadding(i5, 0, i5, 0);
        TextView textView = new TextView(getContext());
        if (ve2.W(chat)) {
            textView.setText(jh6.M0(2131743037, null));
        } else {
            textView.setText(jh6.M0(2131742819, null));
        }
        textView.setTextColor(-1);
        textView.setTextSize(1, 20.0f);
        textView.setTypeface(am.o());
        if (jh6.a0) {
            i = 5;
        } else {
            i = 3;
        }
        textView.setGravity(i | 48);
        ViewGroup viewGroup2 = this.b;
        if (jh6.a0) {
            i2 = 5;
        } else {
            i2 = 3;
        }
        viewGroup2.addView(textView, b1f.d(-2, -2.0f, i2 | 48, 24.0f, 29.0f, 24.0f, 0.0f));
        TextView textView2 = new TextView(getContext());
        textView2.setText(jh6.M0(2131742818, null));
        textView2.setTextColor(-1);
        textView2.setTextSize(1, 14.0f);
        if (jh6.a0) {
            i3 = 5;
        } else {
            i3 = 3;
        }
        textView2.setGravity(i3 | 48);
        this.b.addView(textView2, b1f.d(-2, -2.0f, (jh6.a0 ? 5 : 3) | 48, 24.0f, 62.0f, 24.0f, 0.0f));
        this.k1 = new TextView[3];
        mqc mqcVar = new mqc(context);
        this.h1 = mqcVar;
        mqcVar.setClipChildren(false);
        mqcVar.setOffscreenPageLimit(4);
        mqcVar.setClipToPadding(false);
        am.z3(mqcVar, 2130706432);
        mqcVar.setAdapter(new tg5(this, (byte) 0));
        mqcVar.setPageMargin(0);
        this.b.addView(mqcVar, b1f.d(-1, -1.0f, 1, 0.0f, 100.0f, 0.0f, 130.0f));
        mqcVar.b(new rg5(this));
        View view = new View(getContext());
        GradientDrawable.Orientation orientation = GradientDrawable.Orientation.LEFT_RIGHT;
        view.setBackground(new GradientDrawable(orientation, new int[]{x0, 0}));
        this.b.addView(view, b1f.d(120, -1.0f, 51, 0.0f, 100.0f, 0.0f, 130.0f));
        View view2 = new View(getContext());
        view2.setBackground(new GradientDrawable(orientation, new int[]{0, x0}));
        this.b.addView(view2, b1f.d(120, -1.0f, 53, 0.0f, 100.0f, 0.0f, 130.0f));
        sg5 sg5Var = new sg5(this, getContext());
        this.i1 = sg5Var;
        sg5Var.setMinWidth(am.M(64.0f));
        sg5Var.setTag(-1);
        sg5Var.setTextSize(1, 14.0f);
        int i6 = jwb.ch;
        hxb.X(sg5Var, i6, null);
        sg5Var.setGravity(17);
        sg5Var.setTypeface(am.o());
        sg5Var.setText(jh6.M0(2131742820, null));
        int M = am.M(6.0f);
        int o = vo2.o(jwb.x0(null, i6, false), 76);
        sg5Var.setForeground(jwb.i0(M, M, M, M, 0, o, o));
        sg5Var.setPadding(0, am.M(12.0f), 0, am.M(12.0f));
        sg5Var.setOnClickListener(new tf5(this, (byte) 3));
        this.b.addView(sg5Var, b1f.d(-1, 48.0f, 80, 0.0f, 0.0f, 0.0f, 64.0f));
        LinearLayout linearLayout = new LinearLayout(context);
        this.j1 = linearLayout;
        this.b.addView(linearLayout, b1f.e(-2, 64, 80));
        int i7 = 0;
        while (true) {
            TextView[] textViewArr = this.k1;
            if (i7 >= textViewArr.length) {
                break;
            }
            textViewArr[i7] = new TextView(context);
            this.k1[i7].setTextSize(1, 12.0f);
            this.k1[i7].setTextColor(-1);
            this.k1[i7].setTypeface(am.o());
            this.k1[i7].setPadding(am.M(10.0f), 0, am.M(10.0f), 0);
            this.k1[i7].setGravity(16);
            this.k1[i7].setSingleLine(true);
            this.j1.addView(this.k1[i7], b1f.o(-2, -1));
            TextView[] textViewArr2 = this.k1;
            if (i7 == 0) {
                textViewArr2[i7].setText(jh6.M0(2131742823, null));
            } else if (i7 == 1) {
                textViewArr2[i7].setText(jh6.M0(2131742821, null));
            } else {
                textViewArr2[i7].setText(jh6.M0(2131742822, null));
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
        int i3 = jwb.eh;
        ce ceVar = alertDialog$Builder.a;
        ceVar.J = i3;
        xe5 xe5Var = this.n1.b;
        xe5Var.m2 = false;
        ceVar.S = jh6.M0(2131742897, null);
        if (i == 0) {
            if (xe5Var.P2.b.rtmp_stream) {
                i2 = 2131742900;
            } else {
                i2 = 2131742898;
            }
            ceVar.U = jh6.M0(i2, null);
        } else {
            int i4 = 2131742899;
            if (ve2.W(xe5Var.O2)) {
                if (!xe5Var.P2.b.rtmp_stream) {
                    i4 = 2131743028;
                }
                ceVar.U = jh6.M0(i4, null);
            } else {
                if (!xe5Var.P2.b.rtmp_stream) {
                    i4 = 2131742896;
                }
                ceVar.U = jh6.M0(i4, null);
            }
        }
        ceVar.y0 = false;
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(getContext());
        editTextBoldCursor.setBackgroundDrawable(jwb.U(getContext(), jwb.x0(null, jwb.ci, false), jwb.x0(null, jwb.di, false)));
        LinearLayout linearLayout = new LinearLayout(getContext());
        linearLayout.setOrientation(1);
        alertDialog$Builder.n(linearLayout);
        editTextBoldCursor.setTextSize(1, 16.0f);
        int i5 = jwb.ch;
        hxb.X(editTextBoldCursor, i5, null);
        editTextBoldCursor.setMaxLines(1);
        editTextBoldCursor.setLines(1);
        editTextBoldCursor.setInputType(16385);
        editTextBoldCursor.setGravity(51);
        editTextBoldCursor.setSingleLine(true);
        editTextBoldCursor.setHint(jh6.M0(2131742914, null));
        editTextBoldCursor.setImeOptions(6);
        hxb.D(editTextBoldCursor, jwb.dh, null);
        hxb.l(editTextBoldCursor, 30, i5, null);
        editTextBoldCursor.setCursorSize(am.M(20.0f));
        editTextBoldCursor.setCursorWidth(1.5f);
        editTextBoldCursor.setPadding(0, am.M(4.0f), 0, 0);
        linearLayout.addView(editTextBoldCursor, b1f.t(-1, 36, 51, 24, 0, 24, 12));
        editTextBoldCursor.setOnEditorActionListener(new oh4(alertDialog$Builder, (byte) 2));
        ceVar.k(jwb.x0(null, jwb.Ug, false));
        ceVar.setOnShowListener(new td5(this, ceVar, editTextBoldCursor, (byte) 1));
        ceVar.setOnDismissListener(new qh4(editTextBoldCursor, (byte) 2));
        alertDialog$Builder.j(jh6.M0(2131744491, null), new vf(this, editTextBoldCursor, i, (byte) 6));
        alertDialog$Builder.g(jh6.M0(2131752564, null), new nh4(editTextBoldCursor, (byte) 2));
        ceVar.k(jwb.x0(null, jwb.jh, false));
        ceVar.show();
        ceVar.p(jwb.x0(null, i5, false));
        editTextBoldCursor.requestFocus();
    }
}
