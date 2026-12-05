package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class jo2 extends LinearLayout {
    public final ho2 a;
    public final ho2 b;
    public final ho2 c;
    public final EditTextBoldCursor d;
    public boolean e;
    public final ko2 f;

    public jo2(ko2 ko2Var, Context context) {
        super(context);
        this.f = ko2Var;
        setOrientation(1);
        setPadding(pl.M(14.0f), 0, pl.M(14.0f), 0);
        ho2 ho2Var = new ho2(ko2Var, context);
        this.a = ho2Var;
        ho2Var.a(0);
        addView(ho2Var, j0f.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        ho2 ho2Var2 = new ho2(ko2Var, context);
        this.b = ho2Var2;
        ho2Var2.a(1);
        addView(ho2Var2, j0f.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        ho2 ho2Var3 = new ho2(ko2Var, context);
        this.c = ho2Var3;
        ho2Var3.a(2);
        addView(ho2Var3, j0f.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(21);
        addView(linearLayout, j0f.c(64.0f, -1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 16.0f);
        textView.setText(ag6.M0(2131747339, null).toUpperCase());
        textView.setTypeface(pl.o());
        linearLayout.addView(textView, j0f.k(0.0f, 0.0f, 8.0f, 0.0f, -2, -2));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(lvb.b0(pl.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(ag6.M0(2131751311, null), 6);
        editTextBoldCursor.setTypeface(pl.o());
        editTextBoldCursor.addTextChangedListener(new io2(this));
        editTextBoldCursor.setOnFocusChangeListener(new st0(this, (byte) 3));
        editTextBoldCursor.setOnEditorActionListener(new uh((byte) 3));
        linearLayout.addView(editTextBoldCursor, j0f.o(72, 36));
    }
}
