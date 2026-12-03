package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class jo2 extends LinearLayout {
    public final io2 a;
    public final io2 b;
    public final io2 c;
    public final EditTextBoldCursor d;
    public boolean e;
    public final ko2 f;

    public jo2(ko2 ko2Var, Context context) {
        super(context);
        this.f = ko2Var;
        setOrientation(1);
        setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
        io2 io2Var = new io2(ko2Var, context);
        this.a = io2Var;
        io2Var.a(0);
        addView(io2Var, sye.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        io2 io2Var2 = new io2(ko2Var, context);
        this.b = io2Var2;
        io2Var2.a(1);
        addView(io2Var2, sye.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        io2 io2Var3 = new io2(ko2Var, context);
        this.c = io2Var3;
        io2Var3.a(2);
        addView(io2Var3, sye.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(21);
        addView(linearLayout, sye.c(64.0f, -1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 16.0f);
        textView.setText(qf6.M0(2131747379, null).toUpperCase());
        textView.setTypeface(pl.o());
        linearLayout.addView(textView, sye.k(0.0f, 0.0f, 8.0f, 0.0f, -2, -2));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(wtb.b0(pl.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(qf6.M0(2131751311, null), 6);
        editTextBoldCursor.setTypeface(pl.o());
        editTextBoldCursor.addTextChangedListener(new c58(this));
        editTextBoldCursor.setOnFocusChangeListener(new st0(this, (byte) 3));
        editTextBoldCursor.setOnEditorActionListener(new uh((byte) 3));
        linearLayout.addView(editTextBoldCursor, sye.o(72, 36));
    }
}
