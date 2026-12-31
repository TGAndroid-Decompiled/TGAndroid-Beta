package defpackage;

import org.telegram.tgnet.tl.TL_keyboard;
public final class vr0 extends ur0 {
    public final TL_keyboard.KeyboardInlineButton a;

    public vr0(TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        this.a = keyboardInlineButton;
    }

    @Override
    public final int a() {
        h9c h9cVar = this.a.style;
        if (h9cVar != null) {
            if (h9cVar.bg_success) {
                return 3;
            }
            if (h9cVar.bg_danger) {
                return 4;
            }
            if (h9cVar.bg_primary) {
                return 2;
            }
            return 1;
        }
        return 1;
    }

    @Override
    public final long b() {
        h9c h9cVar = this.a.style;
        if (h9cVar != null) {
            return h9cVar.icon;
        }
        return 0L;
    }

    @Override
    public final String d() {
        return this.a.text;
    }
}
