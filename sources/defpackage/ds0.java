package defpackage;

import org.telegram.tgnet.tl.TL_keyboard;
public final class ds0 extends cs0 {
    public final TL_keyboard.KeyboardInlineButton a;

    public ds0(TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        this.a = keyboardInlineButton;
    }

    @Override
    public final int a() {
        cdc cdcVar = this.a.style;
        if (cdcVar != null) {
            if (cdcVar.bg_success) {
                return 3;
            }
            if (cdcVar.bg_danger) {
                return 4;
            }
            if (cdcVar.bg_primary) {
                return 2;
            }
            return 1;
        }
        return 1;
    }

    @Override
    public final long b() {
        cdc cdcVar = this.a.style;
        if (cdcVar != null) {
            return cdcVar.icon;
        }
        return 0L;
    }

    @Override
    public final String d() {
        return this.a.text;
    }
}
