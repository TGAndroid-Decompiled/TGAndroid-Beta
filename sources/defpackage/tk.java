package defpackage;

import android.net.Uri;
public final class tk implements Runnable {
    public final byte a;
    public final vk b;

    public tk(vk vkVar, byte b) {
        this.a = b;
        this.b = vkVar;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vk vkVar = this.b;
        switch (b) {
            case 0:
                vkVar.a.unregisterReceiver(vkVar.d);
                return;
            case 1:
                vkVar.a();
                return;
            default:
                Uri uri = vk.g;
                vkVar.b();
                return;
        }
    }
}
