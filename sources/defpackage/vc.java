package defpackage;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import org.telegram.tgnet.tl.TL_agent;
public final class vc extends t99 {
    public final bd c;

    public vc(bd bdVar) {
        this.c = bdVar;
    }

    @Override
    public final boolean D(xa9 xa9Var) {
        if (xa9Var.f == 0) {
            return true;
        }
        return false;
    }

    @Override
    public final int b() {
        return this.c.S.size();
    }

    @Override
    public final int d(int i) {
        return ((yc) this.c.S.get(i)).a;
    }

    @Override
    public final void t(xa9 xa9Var, int i) {
        TL_agent.agentModel agentmodel;
        String str;
        int i2;
        bd bdVar = this.c;
        yc ycVar = (yc) bdVar.S.get(i);
        View view = xa9Var.a;
        if ((view instanceof ad) && (agentmodel = ycVar.b) != null) {
            String str2 = bdVar.M;
            if (str2 == null) {
                TL_agent.settings settingsVar = bdVar.y.d;
                if (settingsVar != null) {
                    str2 = settingsVar.model;
                } else {
                    str2 = null;
                }
            }
            ad adVar = (ad) view;
            boolean equals = TextUtils.equals(agentmodel.id, str2);
            adVar.a.setText(agentmodel.name);
            boolean isEmpty = TextUtils.isEmpty(agentmodel.description);
            TextView textView = adVar.b;
            if (!isEmpty) {
                str = agentmodel.description;
            } else {
                str = agentmodel.id;
            }
            textView.setText(str);
            ImageView imageView = adVar.c;
            if (equals) {
                i2 = 0;
            } else {
                i2 = 4;
            }
            imageView.setVisibility(i2);
        } else if (ycVar.a == 3 && (view instanceof TextView)) {
            ((TextView) view).setText(ycVar.c);
        }
    }

    @Override
    public final xa9 x(ViewGroup viewGroup, int i) {
        View view;
        Context context = viewGroup.getContext();
        int i2 = brb.E8;
        bd bdVar = this.c;
        int p1 = brb.p1(0.5f, brb.v0(i2, bdVar.d));
        int i3 = 55;
        if (i == 0) {
            view = new ad(bdVar, context);
        } else if (i == 1) {
            view = new zc(bdVar, context);
        } else {
            int i4 = 5;
            if (i == 3) {
                TextView textView = new TextView(context);
                textView.setTextSize(1, 13.0f);
                textView.setTypeface(hm.o());
                textView.setTextColor(p1);
                textView.setSingleLine();
                if (!nd6.a0) {
                    i4 = 3;
                }
                textView.setGravity(i4 | 80);
                textView.setPadding(hm.L(16.0f), 0, hm.L(16.0f), hm.L(3.0f));
                i3 = 26;
                view = textView;
            } else {
                TextView textView2 = new TextView(context);
                textView2.setTextSize(1, 14.0f);
                textView2.setTextColor(p1);
                if (!nd6.a0) {
                    i4 = 3;
                }
                textView2.setGravity(i4 | 16);
                textView2.setPadding(hm.L(16.0f), 0, hm.L(16.0f), 0);
                textView2.setText(nd6.M0(2131754278, null));
                i3 = 48;
                view = textView2;
            }
        }
        view.setLayoutParams(new ja9(-1, hm.L(i3)));
        return new xa9(view);
    }
}
