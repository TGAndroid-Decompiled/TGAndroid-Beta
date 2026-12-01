package defpackage;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
public final class jua implements Runnable {
    public final byte a;
    public final lua b;

    public jua(lua luaVar, byte b) {
        this.a = b;
        this.b = luaVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lua luaVar = this.b;
        switch (b) {
            case 0:
                if (luaVar.j.isEmpty()) {
                    luaVar.i = true;
                    lua.n = null;
                    kua kuaVar = luaVar.f;
                    if (kuaVar != null) {
                        kuaVar.a = false;
                        luaVar.f = null;
                    }
                    luaVar.d.removeView(luaVar.e);
                    if (luaVar.d.getParent() instanceof ViewGroup) {
                        ((ViewGroup) luaVar.d.getParent()).removeView(luaVar.d);
                        return;
                    }
                    return;
                }
                return;
            default:
                ArrayList arrayList = luaVar.j;
                for (int i = 0; i < arrayList.size(); i++) {
                    ((View) arrayList.get(i)).invalidate();
                }
                return;
        }
    }
}
