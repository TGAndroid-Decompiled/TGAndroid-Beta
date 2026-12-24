package defpackage;

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
public final class bxc extends d4 {
    public int f;
    public int h;
    public String n;
    public final long[] r;

    public bxc(String str) {
        super(str);
        this.n = "";
        this.r = new long[3];
    }

    @Override
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(e());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        s4f.d(1, allocate);
        s4f.d(0, allocate);
        s4f.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        s4f.d(this.f, allocate);
        s4f.d(this.h, allocate);
        s4f.b(allocate, 72.0d);
        s4f.b(allocate, 72.0d);
        allocate.putInt(0);
        s4f.d(1, allocate);
        allocate.put((byte) (dhf.b(this.n) & 255));
        allocate.put(dhf.a(this.n));
        int b = dhf.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        s4f.d(24, allocate);
        s4f.d(65535, allocate);
        writableByteChannel.write((ByteBuffer) allocate.rewind());
        d(writableByteChannel);
    }

    @Override
    public final long getSize() {
        int i;
        long b = b();
        long j = 78 + b;
        if (b + 86 >= 4294967296L) {
            i = 16;
        } else {
            i = 8;
        }
        return j + i;
    }
}
