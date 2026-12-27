package defpackage;

import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
public final class spe extends d4 {
    public int f;
    public int h;
    public String n;
    public final long[] r;

    public spe(String str) {
        super(str);
        this.n = "";
        this.r = new long[3];
    }

    @Override
    public final void getBox(WritableByteChannel writableByteChannel) {
        writableByteChannel.write(e());
        ByteBuffer allocate = ByteBuffer.allocate(78);
        allocate.position(6);
        dyg.d(1, allocate);
        dyg.d(0, allocate);
        dyg.d(0, allocate);
        long[] jArr = this.r;
        allocate.putInt((int) jArr[0]);
        allocate.putInt((int) jArr[1]);
        allocate.putInt((int) jArr[2]);
        dyg.d(this.f, allocate);
        dyg.d(this.h, allocate);
        dyg.b(allocate, 72.0d);
        dyg.b(allocate, 72.0d);
        allocate.putInt(0);
        dyg.d(1, allocate);
        allocate.put((byte) (sah.b(this.n) & 255));
        allocate.put(sah.a(this.n));
        int b = sah.b(this.n);
        while (b < 31) {
            b++;
            allocate.put((byte) 0);
        }
        dyg.d(24, allocate);
        dyg.d(65535, allocate);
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
