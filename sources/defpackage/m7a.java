package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import org.telegram.ui.ActionBar.ActionBarPopupWindow$ActionBarPopupWindowLayout;
public final class m7a extends i9 {
    public final n7a c;

    public m7a(n7a n7aVar, Context context, j63 j63Var) {
        super(context, j63Var, false);
        this.c = n7aVar;
    }

    @Override
    public final void k(ActionBarPopupWindow$ActionBarPopupWindowLayout actionBarPopupWindow$ActionBarPopupWindowLayout) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        actionBarPopupWindow$ActionBarPopupWindowLayout.setBackgroundColor(en2.f(0.18f, -16777216, -1));
        n7a n7aVar = this.c;
        u7a u7aVar = n7aVar.y;
        t7a t7aVar = u7aVar.I;
        if (t7aVar != null && t7aVar.f) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = 2131231935;
        } else if (u7aVar.S.a) {
            i = 2131231930;
        } else {
            i = 2131231929;
        }
        int i5 = i;
        if (z) {
            i2 = 2131744781;
        } else {
            i2 = 2131744782;
        }
        c8 c = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i5, rf6.M0(i2, null), false, u7aVar.s);
        if (!u7aVar.S.a) {
            c.setAlpha(0.5f);
        }
        c.setOnClickListener(new View.OnClickListener(this) {
            public final m7a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m7a m7aVar = this.b;
                switch (b) {
                    case 0:
                        u7a u7aVar2 = m7aVar.c.y;
                        j7a j7aVar = u7aVar2.S;
                        if (!j7aVar.a) {
                            j7a j7aVar2 = u7aVar2.Q;
                            if (j7aVar2 != null) {
                                j7aVar.a = true;
                                j7aVar2.a = true;
                            } else {
                                j7aVar.a = true;
                            }
                            u7aVar2.g(true);
                            u7aVar2.e();
                            u7aVar2.R.a(u7aVar2);
                        }
                        m7a m7aVar2 = u7aVar2.f;
                        if (m7aVar2 != null) {
                            m7aVar2.a();
                            return;
                        }
                        return;
                    default:
                        u7a u7aVar3 = m7aVar.c.y;
                        j7a j7aVar3 = u7aVar3.S;
                        if (j7aVar3.a) {
                            j7a j7aVar4 = u7aVar3.Q;
                            if (j7aVar4 != null) {
                                j7aVar3.a = false;
                                j7aVar4.a = false;
                            } else {
                                j7aVar3.a = false;
                            }
                            u7aVar3.g(true);
                            u7aVar3.e();
                            u7aVar3.R.a(u7aVar3);
                        }
                        m7a m7aVar3 = u7aVar3.f;
                        if (m7aVar3 != null) {
                            m7aVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        if (!u7aVar.S.a) {
            i3 = 2131231933;
        } else {
            i3 = 2131231932;
        }
        c8 c2 = t7.c(false, false, actionBarPopupWindow$ActionBarPopupWindowLayout, i3, rf6.M0(2131744780, null), false, u7aVar.s);
        if (u7aVar.S.a) {
            c2.setAlpha(0.5f);
        }
        c2.setOnClickListener(new View.OnClickListener(this) {
            public final m7a b;

            {
                this.b = this;
            }

            @Override
            public final void onClick(View view) {
                byte b = r2;
                m7a m7aVar = this.b;
                switch (b) {
                    case 0:
                        u7a u7aVar2 = m7aVar.c.y;
                        j7a j7aVar = u7aVar2.S;
                        if (!j7aVar.a) {
                            j7a j7aVar2 = u7aVar2.Q;
                            if (j7aVar2 != null) {
                                j7aVar.a = true;
                                j7aVar2.a = true;
                            } else {
                                j7aVar.a = true;
                            }
                            u7aVar2.g(true);
                            u7aVar2.e();
                            u7aVar2.R.a(u7aVar2);
                        }
                        m7a m7aVar2 = u7aVar2.f;
                        if (m7aVar2 != null) {
                            m7aVar2.a();
                            return;
                        }
                        return;
                    default:
                        u7a u7aVar3 = m7aVar.c.y;
                        j7a j7aVar3 = u7aVar3.S;
                        if (j7aVar3.a) {
                            j7a j7aVar4 = u7aVar3.Q;
                            if (j7aVar4 != null) {
                                j7aVar3.a = false;
                                j7aVar4.a = false;
                            } else {
                                j7aVar3.a = false;
                            }
                            u7aVar3.g(true);
                            u7aVar3.e();
                            u7aVar3.R.a(u7aVar3);
                        }
                        m7a m7aVar3 = u7aVar3.f;
                        if (m7aVar3 != null) {
                            m7aVar3.a();
                            return;
                        }
                        return;
                }
            }
        });
        View l8Var = new l8(ave.B8, u7aVar.s, n7aVar.getContext());
        l8Var.setTag(2131296439, 1);
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(l8Var, g2i.o(-1, 8));
        if (z) {
            i4 = 2131743916;
        } else {
            i4 = 2131743859;
        }
        String M0 = rf6.M0(i4, null);
        j63 j63Var = u7aVar.s;
        TextView textView = new TextView(actionBarPopupWindow$ActionBarPopupWindowLayout.getContext());
        textView.setTextSize(1, 13.0f);
        bwe.X(textView, ave.d5, j63Var);
        textView.setPadding(pm.M(13.0f), pm.M(8.0f), pm.M(13.0f), pm.M(8.0f));
        textView.setText(M0);
        textView.setTag(2131296439, 1);
        textView.setMaxWidth(pm.M(200.0f));
        actionBarPopupWindow$ActionBarPopupWindowLayout.a(textView, g2i.o(-1, -2));
    }
}
