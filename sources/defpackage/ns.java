package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import android.widget.TextView;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import org.telegram.ui.ActionBar.AlertDialog$Builder;
import org.telegram.ui.SessionsActivity;
public final class ns implements View.OnClickListener {
    public final byte a = 0;
    public final Object b;
    public final Object c;
    public Object d;
    public Object e;

    public ns(lha lhaVar, aja ajaVar, aqb aqbVar, SessionsActivity sessionsActivity) {
        this.e = lhaVar;
        this.b = ajaVar;
        this.c = aqbVar;
        this.d = sessionsActivity;
    }

    @Override
    public final void onClick(View view) {
        int id;
        String str;
        Method method;
        byte b = this.a;
        Object obj = this.c;
        Object obj2 = this.b;
        switch (b) {
            case 0:
                View view2 = (View) obj2;
                Method method2 = (Method) this.d;
                if (method2 == null) {
                    Context context = view2.getContext();
                    String str2 = (String) obj;
                    while (context != null) {
                        try {
                            if (!context.isRestricted() && (method = context.getClass().getMethod(str2, View.class)) != null) {
                                this.d = method;
                                this.e = context;
                                method2 = method;
                            }
                        } catch (NoSuchMethodException unused) {
                        }
                        if (context instanceof ContextWrapper) {
                            context = ((ContextWrapper) context).getBaseContext();
                        } else {
                            context = null;
                        }
                    }
                    if (view2.getId() == -1) {
                        str = "";
                    } else {
                        str = " with id '" + view2.getContext().getResources().getResourceEntryName(id) + "'";
                    }
                    StringBuilder p = vs8.p("Could not find method ", str2, "(View) in a parent or ancestor Context for android:onClick attribute defined on view ");
                    p.append(view2.getClass());
                    p.append(str);
                    throw new IllegalStateException(p.toString());
                }
                try {
                    method2.invoke((Context) this.e, view);
                    return;
                } catch (IllegalAccessException e) {
                    as3.e("Could not execute non-public method for android:onClick", e);
                    return;
                } catch (InvocationTargetException e2) {
                    as3.e("Could not execute method for android:onClick", e2);
                    return;
                }
            default:
                AlertDialog$Builder alertDialog$Builder = new AlertDialog$Builder(((lha) this.e).l1.getParentActivity());
                String M0 = ki6.M0(2131743653, null);
                ze zeVar = alertDialog$Builder.a;
                zeVar.X = M0;
                zeVar.V = ki6.M0(2131754026, null);
                alertDialog$Builder.j(ki6.M0(2131743658, null), new bd8(this, (aja) obj2, (aqb) obj, (byte) 12));
                alertDialog$Builder.g(ki6.M0(2131752532, null), null);
                ((SessionsActivity) this.d).showDialog(zeVar);
                TextView textView = (TextView) zeVar.d(-1);
                if (textView != null) {
                    cke.X(textView, aje.k7, null);
                    return;
                }
                return;
        }
    }

    public ns(View view, String str) {
        this.b = view;
        this.c = str;
    }
}
