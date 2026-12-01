package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class m8a extends f9 {
    public final n8a c;

    public m8a(n8a n8aVar, Context context, d73 d73Var) {
        super(context, d73Var, false);
        this.c = n8aVar;
    }

    @Override
    public final void j(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(yn2.f(0.18f, -16777216, -1));
        n8a n8aVar = this.c;
        v8a v8aVar = n8aVar.y;
        u8a u8aVar = v8aVar.F;
        if (u8aVar != null && u8aVar.f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131231929;
        } else if (v8aVar.P.a) {
            i = 2131231924;
        } else {
            i = 2131231923;
        }
        int i5 = i;
        if (z) {
            i2 = 2131745007;
        } else {
            i2 = 2131745008;
        }
        a8 c = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, ue6.M0(i2, null), false, v8aVar.s);
        if (!v8aVar.P.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) {
            public final m8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m8a m8aVar = this.b;
                switch (b) {
                    case 0:
                        v8a v8aVar2 = m8aVar.c.y;
                        j8a j8aVar = v8aVar2.P;
                        if (!j8aVar.a) {
                            j8a j8aVar2 = v8aVar2.N;
                            if (j8aVar2 != null) {
                                j8aVar.a = true;
                                j8aVar2.a = true;
                            } else {
                                j8aVar.a = true;
                            }
                            v8aVar2.g(true);
                            v8aVar2.e();
                            v8aVar2.O.a(v8aVar2);
                        }
                        m8a m8aVar2 = v8aVar2.f;
                        if (m8aVar2 != null) {
                            m8aVar2.a();
                            return;
                        }
                        return;
                    default:
                        v8a v8aVar3 = m8aVar.c.y;
                        j8a j8aVar3 = v8aVar3.P;
                        if (j8aVar3.a) {
                            j8a j8aVar4 = v8aVar3.N;
                            if (j8aVar4 != null) {
                                j8aVar3.a = false;
                                j8aVar4.a = false;
                            } else {
                                j8aVar3.a = false;
                            }
                            v8aVar3.g(true);
                            v8aVar3.e();
                            v8aVar3.O.a(v8aVar3);
                        }
                        m8a m8aVar3 = v8aVar3.f;
                        if (m8aVar3 != null) {
                            m8aVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        if (!v8aVar.P.a) {
            i3 = 2131231927;
        } else {
            i3 = 2131231926;
        }
        a8 c2 = r7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i3, ue6.M0(2131745006, null), false, v8aVar.s);
        if (v8aVar.P.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final m8a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m8a m8aVar = this.b;
                switch (b) {
                    case 0:
                        v8a v8aVar2 = m8aVar.c.y;
                        j8a j8aVar = v8aVar2.P;
                        if (!j8aVar.a) {
                            j8a j8aVar2 = v8aVar2.N;
                            if (j8aVar2 != null) {
                                j8aVar.a = true;
                                j8aVar2.a = true;
                            } else {
                                j8aVar.a = true;
                            }
                            v8aVar2.g(true);
                            v8aVar2.e();
                            v8aVar2.O.a(v8aVar2);
                        }
                        m8a m8aVar2 = v8aVar2.f;
                        if (m8aVar2 != null) {
                            m8aVar2.a();
                            return;
                        }
                        return;
                    default:
                        v8a v8aVar3 = m8aVar.c.y;
                        j8a j8aVar3 = v8aVar3.P;
                        if (j8aVar3.a) {
                            j8a j8aVar4 = v8aVar3.N;
                            if (j8aVar4 != null) {
                                j8aVar3.a = false;
                                j8aVar4.a = false;
                            } else {
                                j8aVar3.a = false;
                            }
                            v8aVar3.g(true);
                            v8aVar3.e();
                            v8aVar3.O.a(v8aVar3);
                        }
                        m8a m8aVar3 = v8aVar3.f;
                        if (m8aVar3 != null) {
                            m8aVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        View j8Var = new j8(etb.H8, v8aVar.s, n8aVar.getContext());
        j8Var.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(j8Var, vxe.o(-1, 8));
        if (z) {
            i4 = 2131744146;
        } else {
            i4 = 2131744089;
        }
        String M0 = ue6.M0(i4, null);
        d73 d73Var = v8aVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        cub.X(textView, etb.j5, d73Var);
        textView.setPadding(gl.M(13.0f), gl.M(8.0f), gl.M(13.0f), gl.M(8.0f));
        textView.setText(M0);
        textView.setTag(2131296439, 1);
        textView.setMaxWidth(gl.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, vxe.o(-1, -2));
    }
}
