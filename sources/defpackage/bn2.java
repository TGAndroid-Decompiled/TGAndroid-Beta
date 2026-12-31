package defpackage;

import android.content.Context;
import android.widget.LinearLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class bn2 extends LinearLayout {
    public final zm2 a;
    public final zm2 b;
    public final zm2 c;
    public final EditTextBoldCursor d;
    public boolean e;
    public final cn2 f;

    public bn2(cn2 cn2Var, Context context) {
        super(context);
        this.f = cn2Var;
        setOrientation(1);
        setPadding(pm.M(14.0f), 0, pm.M(14.0f), 0);
        zm2 zm2Var = new zm2(cn2Var, context);
        this.a = zm2Var;
        zm2Var.a(0);
        addView(zm2Var, g2i.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        zm2 zm2Var2 = new zm2(cn2Var, context);
        this.b = zm2Var2;
        zm2Var2.a(1);
        addView(zm2Var2, g2i.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        zm2 zm2Var3 = new zm2(cn2Var, context);
        this.c = zm2Var3;
        zm2Var3.a(2);
        addView(zm2Var3, g2i.q(-1, -2, 0.0f, 0, 0, 0, 0, 16));
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(0);
        linearLayout.setGravity(21);
        addView(linearLayout, g2i.c(64.0f, -1));
        TextView textView = new TextView(context);
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 16.0f);
        textView.setText(rf6.M0(2131747197, null).toUpperCase());
        textView.setTypeface(pm.o());
        linearLayout.addView(textView, g2i.k(0.0f, 0.0f, 8.0f, 0.0f, -2, -2));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.d = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(ave.Z(pm.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(rf6.M0(2131751277, null), 6);
        editTextBoldCursor.setTypeface(pm.o());
        editTextBoldCursor.addTextChangedListener(new an2(this));
        editTextBoldCursor.setOnFocusChangeListener(new au0(this, (byte) 3));
        editTextBoldCursor.setOnEditorActionListener(new aj((byte) 3));
        linearLayout.addView(editTextBoldCursor, g2i.o(72, 36));
    }
}
