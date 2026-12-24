package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class lr2 extends LinearLayout {
    public final jr2 a;
    public final jr2 b;
    public final jr2 c;
    public final EditTextBoldCursor d;
    public boolean e;
    public final mr2 f;

    public lr2(mr2 mr2Var, Context context) {
        super(context);
        this.f = mr2Var;
        setOrientation(1);
        setPadding(cn.M(14.0f), 0, cn.M(14.0f), 0);
        jr2 jr2Var = new jr2(mr2Var, context);
        this.a = jr2Var;
        jr2Var.a(0);
        addView(jr2Var, mgf.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        jr2 jr2Var2 = new jr2(mr2Var, context);
        this.b = jr2Var2;
        jr2Var2.a(1);
        addView(jr2Var2, mgf.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        jr2 jr2Var3 = new jr2(mr2Var, context);
        this.c = jr2Var3;
        jr2Var3.a(2);
        addView(jr2Var3, mgf.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(21);
        addView(linearLayout, mgf.c(64.0f, -1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 16.0f);
        textView.setText(xo6.M0(2131747227, null).toUpperCase());
        textView.setTypeface(cn.o());
        linearLayout.addView(textView, mgf.k(0.0f, 0.0f, 8.0f, 0.0f, -2, -2));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(l8c.Z(cn.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(xo6.M0(2131751277, null), 6);
        editTextBoldCursor.setTypeface(cn.o());
        editTextBoldCursor.addTextChangedListener(new kr2(this));
        editTextBoldCursor.setOnFocusChangeListener(new qv0(this, (byte) 3));
        editTextBoldCursor.setOnEditorActionListener(new hj((byte) 3));
        linearLayout.addView(editTextBoldCursor, mgf.o(72, 36));
    }
}
