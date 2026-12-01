package defpackage;

import android.view.MenuItem;
import java.lang.reflect.Method;
public final class qkb implements MenuItem.OnMenuItemClickListener {
    public static final Class[] d = {MenuItem.class};
    public final byte a = 0;
    public Object b;
    public Object c;

    public qkb(r57 r57Var, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.c = r57Var;
        this.b = onMenuItemClickListener;
    }

    @Override
    public final boolean onMenuItemClick(MenuItem menuItem) {
        switch (this.a) {
            case 0:
                Object obj = this.b;
                Method method = (Method) this.c;
                boolean z = false;
                try {
                    if (method.getReturnType() == Boolean.TYPE) {
                        z = ((Boolean) method.invoke(obj, menuItem)).booleanValue();
                    } else {
                        method.invoke(obj, menuItem);
                        z = true;
                    }
                } catch (Exception e) {
                    nmb.h(e);
                }
                return z;
            default:
                return ((MenuItem.OnMenuItemClickListener) this.b).onMenuItemClick(((r57) this.c).f(menuItem));
        }
    }

    public qkb() {
    }
}
