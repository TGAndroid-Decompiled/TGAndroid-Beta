package defpackage;

import org.telegram.tgnet.tl.TL_keyboard;
public final class bt0 extends at0 {
    public final TL_keyboard.KeyboardInlineButton a;

    public bt0(TL_keyboard.KeyboardInlineButton keyboardInlineButton) {
        this.a = keyboardInlineButton;
    }

    @Override
    public final int a() {
        t5c t5cVar = this.a.style;
        if (t5cVar != null) {
            if (t5cVar.bg_success) {
                return 3;
            }
            if (t5cVar.bg_danger) {
                return 4;
            }
            if (t5cVar.bg_primary) {
                return 2;
            }
            return 1;
        }
        return 1;
    }

    @Override
    public final long b() {
        t5c t5cVar = this.a.style;
        if (t5cVar != null) {
            return t5cVar.icon;
        }
        return 0L;
    }

    @Override
    public final String d() {
        return this.a.text;
    }
}
