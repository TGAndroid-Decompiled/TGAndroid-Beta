package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class taa extends h9 {
    public final uaa c;

    public taa(uaa uaaVar, Context context, b83 b83Var) {
        super(context, b83Var, false);
        this.c = uaaVar;
    }

    @Override
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(qo2.f(0.18f, -16777216, -1));
        uaa uaaVar = this.c;
        cba cbaVar = uaaVar.y;
        bba bbaVar = cbaVar.F;
        if (bbaVar != null && bbaVar.f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131231929;
        } else if (cbaVar.P.a) {
            i = 2131231924;
        } else {
            i = 2131231923;
        }
        int i5 = i;
        if (z) {
            i2 = 2131744962;
        } else {
            i2 = 2131744963;
        }
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, fg6.M0(i2, null), false, cbaVar.s);
        if (!cbaVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) {
            public final taa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                taa taaVar = this.b;
                switch (b) {
                    case 0:
                        cba cbaVar2 = taaVar.c.y;
                        qaa qaaVar = cbaVar2.P;
                        if (!qaaVar.a) {
                            qaa qaaVar2 = cbaVar2.N;
                            if (qaaVar2 != null) {
                                qaaVar.a = true;
                                qaaVar2.a = true;
                            } else {
                                qaaVar.a = true;
                            }
                            cbaVar2.g(true);
                            cbaVar2.e();
                            cbaVar2.O.a(cbaVar2);
                        }
                        taa taaVar2 = cbaVar2.f;
                        if (taaVar2 != null) {
                            taaVar2.a();
                            return;
                        }
                        return;
                    default:
                        cba cbaVar3 = taaVar.c.y;
                        qaa qaaVar3 = cbaVar3.P;
                        if (qaaVar3.a) {
                            qaa qaaVar4 = cbaVar3.N;
                            if (qaaVar4 != null) {
                                qaaVar3.a = false;
                                qaaVar4.a = false;
                            } else {
                                qaaVar3.a = false;
                            }
                            cbaVar3.g(true);
                            cbaVar3.e();
                            cbaVar3.O.a(cbaVar3);
                        }
                        taa taaVar3 = cbaVar3.f;
                        if (taaVar3 != null) {
                            taaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        if (!cbaVar.P.a) {
            i3 = 2131231927;
        } else {
            i3 = 2131231926;
        }
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i3, fg6.M0(2131744961, null), false, cbaVar.s);
        if (cbaVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final taa b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                taa taaVar = this.b;
                switch (b) {
                    case 0:
                        cba cbaVar2 = taaVar.c.y;
                        qaa qaaVar = cbaVar2.P;
                        if (!qaaVar.a) {
                            qaa qaaVar2 = cbaVar2.N;
                            if (qaaVar2 != null) {
                                qaaVar.a = true;
                                qaaVar2.a = true;
                            } else {
                                qaaVar.a = true;
                            }
                            cbaVar2.g(true);
                            cbaVar2.e();
                            cbaVar2.O.a(cbaVar2);
                        }
                        taa taaVar2 = cbaVar2.f;
                        if (taaVar2 != null) {
                            taaVar2.a();
                            return;
                        }
                        return;
                    default:
                        cba cbaVar3 = taaVar.c.y;
                        qaa qaaVar3 = cbaVar3.P;
                        if (qaaVar3.a) {
                            qaa qaaVar4 = cbaVar3.N;
                            if (qaaVar4 != null) {
                                qaaVar3.a = false;
                                qaaVar4.a = false;
                            } else {
                                qaaVar3.a = false;
                            }
                            cbaVar3.g(true);
                            cbaVar3.e();
                            cbaVar3.O.a(cbaVar3);
                        }
                        taa taaVar3 = cbaVar3.f;
                        if (taaVar3 != null) {
                            taaVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        View l8Var = new l8(svb.H8, cbaVar.s, uaaVar.getContext());
        l8Var.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, n0f.o(-1, 8));
        if (z) {
            i4 = 2131744098;
        } else {
            i4 = 2131744041;
        }
        String M0 = fg6.M0(i4, null);
        b83 b83Var = cbaVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        qwb.X(textView, svb.j5, b83Var);
        textView.setPadding(ul.M(13.0f), ul.M(8.0f), ul.M(13.0f), ul.M(8.0f));
        textView.setText(M0);
        textView.setTag(2131296439, 1);
        textView.setMaxWidth(ul.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, n0f.o(-1, -2));
    }
}
