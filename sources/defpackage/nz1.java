package defpackage;

import org.telegram.tgnet.tl.TL_iv;
import org.telegram.ui.Components.ChatActivityEnterView;
public final class nz1 implements hyc {
    public final byte a;
    public final ChatActivityEnterView b;
    public final long c;

    public nz1(ChatActivityEnterView chatActivityEnterView, long j, byte b) {
        this.a = b;
        this.b = chatActivityEnterView;
        this.c = j;
    }

    @Override
    public final void a(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.a;
        long j = this.c;
        switch (b) {
            case 0:
                Integer num = (Integer) obj2;
                Integer num2 = (Integer) obj3;
                Boolean bool = (Boolean) obj4;
                float f = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView = this.b;
                chatActivityEnterView.I1((TL_iv.RichMessage) obj);
                if (chatActivityEnterView.d() && num.intValue() == 0) {
                    el.I(chatActivityEnterView.G3, j, new l02(chatActivityEnterView), chatActivityEnterView.N4);
                    return;
                } else {
                    chatActivityEnterView.L1(bool.booleanValue(), num.intValue(), num2.intValue(), 0L, true);
                    return;
                }
            default:
                Integer num3 = (Integer) obj2;
                Integer num4 = (Integer) obj3;
                Boolean bool2 = (Boolean) obj4;
                float f2 = ChatActivityEnterView.s9;
                ChatActivityEnterView chatActivityEnterView2 = this.b;
                chatActivityEnterView2.I0.setText((CharSequence) obj);
                if (chatActivityEnterView2.R2 != null) {
                    chatActivityEnterView2.x0();
                    return;
                } else if (chatActivityEnterView2.d() && num3.intValue() == 0) {
                    el.I(chatActivityEnterView2.G3, j, new i02(chatActivityEnterView2, (byte) 2), chatActivityEnterView2.N4);
                    return;
                } else {
                    chatActivityEnterView2.L1(bool2.booleanValue(), num3.intValue(), num4.intValue(), 0L, true);
                    return;
                }
        }
    }
}
