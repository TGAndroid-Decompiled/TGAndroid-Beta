package defpackage;

import android.content.pm.ShortcutManager;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.tasks.OnFailureListener;
import java.io.FileNotFoundException;
import org.telegram.tgnet.InputSerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;
import org.telegram.tgnet.tl.TL_bots;
public final class bqa implements jic, md, rub, sub, kqa, OnFailureListener, ric, Vector.TLDeserializer {
    public final byte a;

    public static ShortcutManager c(Object obj) {
        return (ShortcutManager) obj;
    }

    public static Class f() {
        return ShortcutManager.class;
    }

    public static void h(Object obj) {
        throw new IllegalArgumentException(obj.toString());
    }

    public static void j(Object obj, String str) {
        throw new FileNotFoundException(str + obj);
    }

    public static void k(Throwable th) {
        throw new IllegalStateException(th);
    }

    @Override
    public final void a(int i, View view) {
        ((a3b) view).setColor(i);
    }

    @Override
    public final float b(RecyclerView recyclerView) {
        return mqa.j(recyclerView);
    }

    @Override
    public final TLObject deserialize(InputSerializedData inputSerializedData, int i, boolean z) {
        switch (this.a) {
            case 19:
                return TLRPC.AttachMenuPeerType.TLdeserialize(inputSerializedData, i, z);
            case 20:
                return TLRPC.TL_attachMenuBotIcon.TLdeserialize(inputSerializedData, i, z);
            case 21:
                return TLRPC.TL_attachMenuBotIconColor.TLdeserialize(inputSerializedData, i, z);
            case 22:
                return TLRPC.AttachMenuBot.TLdeserialize(inputSerializedData, i, z);
            case 23:
                return TLRPC.User.TLdeserialize(inputSerializedData, i, z);
            case 24:
                return TLRPC.RestrictionReason.TLdeserialize(inputSerializedData, i, z);
            case 25:
                return TLRPC.TL_username.TLdeserialize(inputSerializedData, i, z);
            case 26:
                return TL_bots.BotInfo.TLdeserialize(inputSerializedData, i, z);
            case 27:
                return TLRPC.TL_messageRange.TLdeserialize(inputSerializedData, i, z);
            case 28:
                return TLRPC.TL_channelAdminLogEvent.TLdeserialize(inputSerializedData, i, z);
            default:
                return TLRPC.Chat.TLdeserialize(inputSerializedData, i, z);
        }
    }

    @Override
    public final int e(View view) {
        return ((a3b) view).y;
    }

    @Override
    public final Object g(Integer num, Object obj) {
        Integer num2 = (Integer) obj;
        switch (this.a) {
            case 4:
                if (num.intValue() == 0) {
                    return of6.G(num2.intValue(), "MaximumReactionsValue", new Object[0]);
                }
                return String.valueOf(num2);
            default:
                if (num.intValue() == 0) {
                    if (num2.intValue() == 0) {
                        return of6.M0(2131748548, null);
                    }
                    return of6.H(',', "Stars", num2.intValue());
                }
                return String.valueOf(num2);
        }
    }

    @Override
    public final RecyclerView i(View view) {
        return ((b5b) view).a;
    }

    @Override
    public final void n(pd pdVar, int i) {
        switch (this.a) {
            case 6:
                p0b.b2(new odc(6, null));
                return;
            default:
                pdVar.dismiss();
                return;
        }
    }

    @Override
    public final void q(RecyclerView recyclerView) {
        cn9.d(recyclerView);
    }

    public bqa(byte b) {
        this.a = b;
    }

    @Override
    public final void onFailure(Exception exc) {
    }
}
