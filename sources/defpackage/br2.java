package defpackage;

import android.content.Context;
import android.graphics.Color;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import org.telegram.ui.Components.EditTextBoldCursor;
public final class br2 extends FrameLayout {
    public final TextView a;
    public final yq2 b;
    public final EditTextBoldCursor c;
    public byte d;
    public boolean e;
    public final er2 f;

    public br2(er2 er2Var, Context context) {
        super(context);
        this.f = er2Var;
        TextView textView = new TextView(context);
        this.a = textView;
        textView.setTextColor(-1711276033);
        textView.setTextSize(1, 14.0f);
        textView.setTypeface(an.o());
        addView(textView, tzg.d(-2, -2.0f, 3, 8.0f, 0.0f, 8.0f, 0.0f));
        yq2 yq2Var = new yq2(er2Var, context);
        this.b = yq2Var;
        addView(yq2Var, tzg.d(-1, -1.0f, 3, 0.0f, 16.0f, 78.0f, 0.0f));
        EditTextBoldCursor editTextBoldCursor = new EditTextBoldCursor(context);
        this.c = editTextBoldCursor;
        editTextBoldCursor.setTextSize(1, 16.0f);
        editTextBoldCursor.setBackground(ord.Z(an.M(10.0f), 436207615));
        editTextBoldCursor.setPadding(0, 0, 0, 0);
        editTextBoldCursor.setTextColor(-1);
        editTextBoldCursor.setGravity(17);
        editTextBoldCursor.setSingleLine();
        editTextBoldCursor.setImeOptions(6);
        editTextBoldCursor.setImeActionLabel(qo6.M0(2131751277, null), 6);
        editTextBoldCursor.setInputType(2);
        editTextBoldCursor.setTypeface(an.o());
        editTextBoldCursor.addTextChangedListener(new f10(this));
        editTextBoldCursor.setOnFocusChangeListener(new lv0(this, (byte) 2));
        editTextBoldCursor.setOnEditorActionListener(new gj((byte) 2));
        addView(editTextBoldCursor, tzg.e(72, 36, 85));
    }

    public final void a(int i) {
        this.d = i;
        this.b.c = i;
        TextView textView = this.a;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    textView.setText(qo6.M0(2131747232, null).toUpperCase());
                }
            } else {
                textView.setText(qo6.M0(2131747231, null).toUpperCase());
            }
        } else {
            textView.setText(qo6.M0(2131747229, null).toUpperCase());
        }
        b();
    }

    public final void b() {
        this.e = true;
        yq2 yq2Var = this.b;
        yq2Var.d = gr2.p(yq2Var.e.o1, 255);
        yq2Var.a();
        yq2Var.invalidate();
        EditTextBoldCursor editTextBoldCursor = this.c;
        int selectionStart = editTextBoldCursor.getSelectionStart();
        int selectionEnd = editTextBoldCursor.getSelectionEnd();
        byte b = this.d;
        er2 er2Var = this.f;
        if (b != 0) {
            if (b != 1) {
                if (b == 2) {
                    editTextBoldCursor.setText(String.valueOf(Color.blue(er2Var.o1)));
                }
            } else {
                editTextBoldCursor.setText(String.valueOf(Color.green(er2Var.o1)));
            }
        } else {
            editTextBoldCursor.setText(String.valueOf(Color.red(er2Var.o1)));
        }
        editTextBoldCursor.setSelection(selectionStart, selectionEnd);
        this.e = false;
    }

    @Override
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(an.M(52.0f), 1073741824));
    }
}
